package org.example.model;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.example.math.Vector3f;
import org.example.math.VectorMath;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


class NormalCalculatorTest {

    @Test
    public void testPolygonNormalCounterClockwiseIsPlusZ() {
        Vector3f n = NormalCalculator.calculatePolygonNormal(
                new Vector3f(0, 0, 0), new Vector3f(1, 0, 0), new Vector3f(0, 1, 0));
        Assertions.assertTrue(n.equals(new Vector3f(0, 0, 1)));
    }

    @Test
    public void testPolygonNormalClockwiseIsMinusZ() {
        Vector3f n = NormalCalculator.calculatePolygonNormal(
                new Vector3f(0, 0, 0), new Vector3f(0, 1, 0), new Vector3f(1, 0, 0));
        Assertions.assertTrue(n.equals(new Vector3f(0, 0, -1)));
    }

    @Test
    public void testPolygonNormalIsNormalized() {
        Vector3f n = NormalCalculator.calculatePolygonNormal(
                new Vector3f(0, 0, 0), new Vector3f(5, 0, 0), new Vector3f(0, 7, 0));
        Assertions.assertEquals(1f, VectorMath.length(n), 1e-6f);
    }

    @Test
    public void testDegeneratePolygonGivesZeroNormal() {
        Vector3f n = NormalCalculator.calculatePolygonNormal(
                new Vector3f(0, 0, 0), new Vector3f(1, 1, 1), new Vector3f(2, 2, 2));
        Assertions.assertTrue(n.equals(new Vector3f(0, 0, 0)));
    }
    private static ArrayList<Vector3f> verts(float[][] coords) {
        ArrayList<Vector3f> list = new ArrayList<>();
        for (float[] c : coords) list.add(new Vector3f(c[0], c[1], c[2]));
        return list;
    }

    private static List<Integer> poly(Integer... indices) {
        return new ArrayList<>(Arrays.asList(indices));
    }

    private static void assertVec(Vector3f expected, Vector3f actual) {
        Assertions.assertTrue(expected.equals(actual),
                "expected (" + expected.x + "," + expected.y + "," + expected.z + ") but was ("
                        + actual.x + "," + actual.y + "," + actual.z + ")");
    }

    @Test
    public void testFlatQuadAllVertexNormalsEqual() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{1,1,0},{0,1,0}});
        List<List<Integer>> polygons = Arrays.asList(poly(0, 1, 2, 3));

        ArrayList<Vector3f> n = NormalCalculator.calculateVertexNormals(v, polygons);

        Assertions.assertEquals(4, n.size());
        for (Vector3f x : n) assertVec(new Vector3f(0, 0, 1), x);
    }

    @Test
    public void testSharedVertexIsAverageOfPolygonNormals() {
        // треугольник A (0,1,2) -> нормаль +z, треугольник B (0,3,1) -> нормаль +y
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{0,1,0},{0,0,1}});
        List<List<Integer>> polygons = Arrays.asList(poly(0, 1, 2), poly(0, 3, 1));

        ArrayList<Vector3f> n = NormalCalculator.calculateVertexNormals(v, polygons);

        float s = (float) (1 / Math.sqrt(2));
        assertVec(new Vector3f(0, s, s), n.get(0));   // общая вершина
        assertVec(new Vector3f(0, 0, 1), n.get(2));   // только в A
        assertVec(new Vector3f(0, 1, 0), n.get(3));   // только в B
    }

    @Test
    public void testCubeCornerNormalsPointOutward() {
        ArrayList<Vector3f> v = verts(new float[][]{
                {0,0,0},{1,0,0},{1,1,0},{0,1,0},
                {0,0,1},{1,0,1},{1,1,1},{0,1,1}});
        List<List<Integer>> faces = Arrays.asList(
                poly(0, 3, 2, 1), poly(4, 5, 6, 7),
                poly(0, 1, 5, 4), poly(3, 7, 6, 2),
                poly(0, 4, 7, 3), poly(1, 2, 6, 5));

        ArrayList<Vector3f> n = NormalCalculator.calculateVertexNormals(v, faces);

        float s = (float) (1 / Math.sqrt(3));
        assertVec(new Vector3f(-s, -s, -s), n.get(0));
        assertVec(new Vector3f(s, s, s), n.get(6));
    }

    @Test
    public void testUnusedVertexHasZeroNormal() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{0,1,0},{5,5,5}});
        ArrayList<Vector3f> n = NormalCalculator.calculateVertexNormals(
                v, Arrays.asList(poly(0, 1, 2)));
        assertVec(new Vector3f(0, 0, 0), n.get(3));
    }

    @Test
    public void testNoPolygonsGivesZeroNormals() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0}});
        ArrayList<Vector3f> n = NormalCalculator.calculateVertexNormals(v, new ArrayList<>());
        Assertions.assertEquals(2, n.size());
        assertVec(new Vector3f(0, 0, 0), n.get(0));
    }

    @Test
    public void testPolygonWithTwoVerticesThrows() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{0,1,0}});
        Assertions.assertThrows(NormalCalculationException.class,
                () -> NormalCalculator.calculateVertexNormals(v, Arrays.asList(poly(0, 1))));
    }

    @Test
    public void testIndexOutOfRangeThrows() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{0,1,0}});
        Assertions.assertThrows(NormalCalculationException.class,
                () -> NormalCalculator.calculateVertexNormals(v, Arrays.asList(poly(0, 1, 3))));
    }

    @Test
    public void testNegativeIndexThrows() {
        ArrayList<Vector3f> v = verts(new float[][]{{0,0,0},{1,0,0},{0,1,0}});
        Assertions.assertThrows(NormalCalculationException.class,
                () -> NormalCalculator.calculateVertexNormals(v, Arrays.asList(poly(0, 1, -1))));
    }
}