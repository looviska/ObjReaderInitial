package org.example.model;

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
}