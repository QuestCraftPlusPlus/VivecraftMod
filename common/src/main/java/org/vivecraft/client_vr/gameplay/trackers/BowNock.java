package org.vivecraft.client_vr.gameplay.trackers;

import org.joml.Vector3f;
import org.joml.Vector3fc;

final class BowNock {
    static final float ANGLE = 20.0F;
    private static final float MIN_DOT = (float) Math.cos(Math.toRadians(ANGLE));

    private BowNock() {}

    static boolean aligned(Vector3fc direction, Vector3fc arrow) {
        float dot = direction.dot(arrow);
        return Float.isFinite(dot) && dot >= MIN_DOT;
    }

    // OpenXR may supply aim rotation for both poses. Keep the hand axis for traditional draws.
    static Vector3f direction(Vector3f handDown, Vector3f pointer, Vector3fc arrow) {
        return !aligned(handDown, arrow) && aligned(pointer, arrow) ? pointer : handDown;
    }

    static Vector3f stringOffset(Vector3fc direction, float worldScale, float maxDraw) {
        return direction.mul(-0.5F * maxDraw * worldScale, new Vector3f());
    }
}
