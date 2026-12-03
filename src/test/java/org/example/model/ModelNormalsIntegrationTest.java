package org.example.model;

import org.example.math.Vector3f;
import org.example.math.VectorMath;
import org.example.objreader.ObjReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ModelNormalsIntegrationTest {

    private static final String CUBE =
            "v 0 0 0\nv 1 0 0\nv 1 1 0\nv 0 1 0\n" +
                    "v 0 0 1\nv 1 0 1\nv 1 1 1\nv 0 1 1\n" +
                    "f 1 4 3 2\nf 5 6 7 8\nf 1 2 6 5\nf 4 8 7 3\nf 1 5 8 4\nf 2 3 7 6\n";

    @Test
    public void testRecalculateFillsNormalsForModelWithoutThem() {
        Model model = ObjReader.read(CUBE);
        Assertions.assertTrue(model.normals.isEmpty());

        ModelNormals.recalculate(model);

        Assertions.assertEquals(model.vertices.size(), model.normals.size());
        for (Vector3f n : model.normals) {
            Assertions.assertEquals(1f, VectorMath.length(n), 1e-5f);
        }
        for (Polygon p : model.polygons) {
            Assertions.assertEquals(p.getVertexIndices(), p.getNormalIndices());
        }
    }

    @Test
    public void testCubeCornerNormalPointsOutward() {
        Model model = ObjReader.read(CUBE);

        ModelNormals.recalculate(model);

        Vector3f corner = model.normals.get(0); // вершина (0,0,0)
        Assertions.assertTrue(corner.x < 0 && corner.y < 0 && corner.z < 0);
    }

    @Test
    public void testRecalculateOverwritesFileNormals() {
        String withWrongNormals = CUBE + "vn 0 0 1\n";
        Model model = ObjReader.read(withWrongNormals);
        Assertions.assertEquals(1, model.normals.size());

        ModelNormals.recalculate(model);

        Assertions.assertEquals(8, model.normals.size());
    }
}