package org.example.math;

public final class VectorMath {
    private static final float EPS = 1e-8f;

    private VectorMath() {}

    public static Vector3f subtract(Vector3f a, Vector3f b) {
        return new Vector3f(a.x - b.x, a.y - b.y, a.z - b.z);
    }

    public static Vector3f add(Vector3f a, Vector3f b) {
        return new Vector3f(a.x + b.x, a.y + b.y, a.z + b.z);
    }

    public static Vector3f divide(Vector3f v, float k) {
        return new Vector3f(v.x / k, v.y / k, v.z / k);
    }

    public static Vector3f cross(Vector3f a, Vector3f b) {
        return new Vector3f(
                a.y * b.z - a.z * b.y,
                a.z * b.x - a.x * b.z,
                a.x * b.y - a.y * b.x);
    }

    public static float length(Vector3f v) {
        return (float) Math.sqrt(v.x * v.x + v.y * v.y + v.z * v.z);
    }

    /** Единичный вектор; для нулевого (вырожденного) вектора возвращает нулевой. */
    public static Vector3f normalize(Vector3f v) {
        float len = length(v);
        if (len < EPS) {
            return new Vector3f(0, 0, 0);
        }
        return divide(v, len);
    }
}