package com.nhom.studentmgmt.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScoreCalculatorTest {

    @Test
    void testCalculateTotal() {
        assertEquals(0.0, ScoreCalculator.calculateTotal(0.0, 0.0));
        assertEquals(4.9, ScoreCalculator.calculateTotal(4.9, 4.9));
        assertEquals(5.0, ScoreCalculator.calculateTotal(5.0, 5.0));
        assertEquals(6.5, ScoreCalculator.calculateTotal(6.5, 6.5));
        assertEquals(8.0, ScoreCalculator.calculateTotal(8.0, 8.0));
        assertEquals(10.0, ScoreCalculator.calculateTotal(10.0, 10.0));
        // Kiểm tra làm tròn 1 chữ số thập phân: 7.5*0.4 + 8.4*0.6 = 3.0 + 5.04 = 8.04 -> 8.0
        assertEquals(8.0, ScoreCalculator.calculateTotal(7.5, 8.4));
    }

    @Test
    void testClassifyBoundaryCases() {
        assertEquals("Yếu", ScoreCalculator.classify(0.0));
        assertEquals("Yếu", ScoreCalculator.classify(4.9));
        assertEquals("Trung bình", ScoreCalculator.classify(5.0));
        assertEquals("Khá", ScoreCalculator.classify(6.5));
        assertEquals("Giỏi", ScoreCalculator.classify(8.0));
        assertEquals("Giỏi", ScoreCalculator.classify(10.0));
    }

    @Test
    void testIsPassedBoundaryCases() {
        assertFalse(ScoreCalculator.isPassed(0.0));
        assertFalse(ScoreCalculator.isPassed(4.9));
        assertTrue(ScoreCalculator.isPassed(5.0));
        assertTrue(ScoreCalculator.isPassed(6.5));
        assertTrue(ScoreCalculator.isPassed(8.0));
        assertTrue(ScoreCalculator.isPassed(10.0));
    }
}