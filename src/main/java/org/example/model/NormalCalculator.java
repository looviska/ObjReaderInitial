package org.example.model;

import org.example.math.Vector3f;
import org.example.math.VectorMath;

public final class NormalCalculator {

    private NormalCalculator() {}

    /** Нормаль к полигону по трём его вершинам (обход против часовой стрелки). */
    public static Vector3f calculatePolygonNormal(Vector3f a, Vector3f b, Vector3f c) {
        Vector3f ab = VectorMath.subtract(b, a);
        Vector3f ac = VectorMath.subtract(c, a);
        return VectorMath.normalize(VectorMath.cross(ab, ac));
    }
}