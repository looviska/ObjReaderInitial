package org.example.model;

import org.example.math.Vector3f;

import java.util.ArrayList;
import java.util.List;

public final class ModelNormals {

    private ModelNormals() {}

    /** Игнорирует нормали из файла и заменяет их вычисленными. */
    public static void recalculate(Model model) {
        List<List<Integer>> indices = new ArrayList<>();
        for (Polygon polygon : model.polygons) {
            indices.add(polygon.getVertexIndices());
        }
        model.normals = NormalCalculator.calculateVertexNormals(model.vertices, indices);

        // нормаль вершины i лежит в normals[i], поэтому индексы нормалей = индексы вершин
        for (Polygon polygon : model.polygons) {
            polygon.setNormalIndices(new ArrayList<>(polygon.getVertexIndices()));
        }
    }
}