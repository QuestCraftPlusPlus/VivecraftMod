package org.vivecraft.client_vr.gameplay.trackers;

import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BowNockTest {
    @Test
    void parallelPointersPutStringBehindBowAtHalfDraw() {
        for (float yaw : new float[]{ 0F, 1.2F, -1.2F }) {
            for (float scale : new float[]{ 0.5F, 1F, 2F }) {
                Vector3f hand = new Vector3f(0, -1, 0);
                Vector3f pointer = new Vector3f(0, 0, -1).rotateY(yaw);
                Vector3f arrow = new Vector3f(pointer);
                assertFalse(BowNock.aligned(hand, arrow));
                Vector3f direction = BowNock.direction(hand, pointer, arrow);
                assertTrue(BowNock.aligned(direction, arrow));
                Vector3f expected = new Vector3f(0, 0, 0.2F * scale).rotateY(yaw);
                assertTrue(expected.equals(BowNock.stringOffset(direction, scale, 0.4F), 1E-6F));
                assertEquals(arrow, pointer);
            }
        }
    }

    @Test
    void traditionalDrawKeepsItsAxisEvenWhenBothQualify() {
        Vector3f hand = new Vector3f(0, -1, 0);
        Vector3f arrow = new Vector3f(hand);
        assertSame(hand, BowNock.direction(hand, new Vector3f(0, 0, -1), arrow));
        assertSame(hand, BowNock.direction(hand, new Vector3f(hand).rotateX(0.1F), arrow));
        assertEquals(new Vector3f(0, 0.2F, 0), new Vector3f().add(BowNock.stringOffset(hand, 1F, 0.4F)));
    }

    @Test
    void parallelDrawRespectsExistingCone() {
        Vector3f hand = new Vector3f(0, -1, 0);
        Vector3f pointer = new Vector3f(0, 0, -1);
        for (float degrees : new float[]{ 0F, 19.99F, 20.01F, 90F, 180F }) {
            Vector3f arrow = new Vector3f(pointer).rotateY((float) Math.toRadians(degrees));
            assertEquals(degrees <= 20F, BowNock.aligned(BowNock.direction(hand, pointer, arrow), arrow));
        }
    }

    @Test
    void invalidArrowDoesNotNock() {
        Vector3f hand = new Vector3f(0, -1, 0);
        Vector3f pointer = new Vector3f(0, 0, -1);
        for (Vector3f arrow : new Vector3f[]{ new Vector3f(), new Vector3f(Float.NaN), new Vector3f(Float.NEGATIVE_INFINITY) }) {
            assertFalse(BowNock.aligned(BowNock.direction(hand, pointer, arrow), arrow));
        }
    }
}
