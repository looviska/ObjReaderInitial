package org.example.math;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class VectorMathTest {

    @Test
    public void testSubtract() {
        Vector3f r = VectorMath.subtract(new Vector3f(3, 2, 1), new Vector3f(1, 1, 1));
        Assertions.assertTrue(r.equals(new Vector3f(2, 1, 0)));
    }

    @Test
    public void testAdd() {
        Vector3f r = VectorMath.add(new Vector3f(1, 2, 3), new Vector3f(4, 5, 6));
        Assertions.assertTrue(r.equals(new Vector3f(5, 7, 9)));
    }

    @Test
    public void testDivide() {
        Vector3f r = VectorMath.divide(new Vector3f(2, 4, 6), 2);
        Assertions.assertTrue(r.equals(new Vector3f(1, 2, 3)));
    }

    @Test
    public void testCrossXY() {
        Vector3f r = VectorMath.cross(new Vector3f(1, 0, 0), new Vector3f(0, 1, 0));
        Assertions.assertTrue(r.equals(new Vector3f(0, 0, 1)));
    }

    @Test
    public void testCrossIsAnticommutative() {
        Vector3f r = VectorMath.cross(new Vector3f(0, 1, 0), new Vector3f(1, 0, 0));
        Assertions.assertTrue(r.equals(new Vector3f(0, 0, -1)));
    }

    @Test
    public void testCrossOfParallelVectorsIsZero() {
        Vector3f r = VectorMath.cross(new Vector3f(1, 2, 3), new Vector3f(2, 4, 6));
        Assertions.assertTrue(r.equals(new Vector3f(0, 0, 0)));
    }

    @Test
    public void testLength() {
        Assertions.assertEquals(5f, VectorMath.length(new Vector3f(3, 4, 0)), 1e-6f);
    }

    @Test
    public void testNormalizeGivesUnitLength() {
        Vector3f r = VectorMath.normalize(new Vector3f(3, 4, 0));
        Assertions.assertEquals(1f, VectorMath.length(r), 1e-6f);
        Assertions.assertTrue(r.equals(new Vector3f(0.6f, 0.8f, 0)));
    }

    @Test
    public void testNormalizeZeroVectorGivesZero() {
        Vector3f r = VectorMath.normalize(new Vector3f(0, 0, 0));
        Assertions.assertTrue(r.equals(new Vector3f(0, 0, 0)));
    }
}