package org.example.model;

import org.example.math.Vector3f;
import org.example.math.VectorMath;

import java.util.ArrayList;
import java.util.List;

public final class NormalCalculator {

    private NormalCalculator() {}

    /** Нормаль к полигону по трём его вершинам (обход против часовой стрелки). */
    public static Vector3f calculatePolygonNormal(Vector3f a, Vector3f b, Vector3f c) {
        Vector3f ab = VectorMath.subtract(b, a);
        Vector3f ac = VectorMath.subtract(c, a);
        return VectorMath.normalize(VectorMath.cross(ab, ac));
    }

    /**
     * Нормали вершин: сумма нормалей полигонов, в которых участвует вершина,
     * делится на их количество и нормализуется.
     * i-й элемент результата соответствует i-й вершине.
     */
    public static ArrayList<Vector3f> calculateVertexNormals(
            List<Vector3f> vertices, List<List<Integer>> polygons) {

        int n = vertices.size();
        Vector3f[] sums = new Vector3f[n];
        int[] counts = new int[n];
        for (int i = 0; i < n; i++) {
            sums[i] = new Vector3f(0, 0, 0);
        }

        for (List<Integer> indices : polygons) {
            checkPolygon(indices, n);
            Vector3f normal = calculatePolygonNormal(
                    vertices.get(indices.get(0)),
                    vertices.get(indices.get(1)),
                    vertices.get(indices.get(2)));
            for (int index : indices) {
                sums[index] = VectorMath.add(sums[index], normal);
                counts[index]++;
            }
        }

        ArrayList<Vector3f> result = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            // max(..., 1): у вершины без полигонов получится нулевая нормаль, а не деление на 0
            Vector3f mean = VectorMath.divide(sums[i], Math.max(counts[i], 1));
            result.add(VectorMath.normalize(mean));
        }
        return result;
    }

    private static void checkPolygon(List<Integer> indices, int vertexCount) {
        if (indices.size() < 3) {
            throw new NormalCalculationException(
                    "Polygon must have at least 3 vertices, got " + indices.size());
        }
        for (int index : indices) {
            if (index < 0 || index >= vertexCount) {
                throw new NormalCalculationException(
                        "Vertex index " + index + " is out of range [0, " + vertexCount + ")");
            }
        }
    }
}