/* Лаб 11 B1 — Сул assertion-уудыг яг утгын шалгалтаар сайжруулсан тестүүд. */
package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    @Test
    void letterGrade_returnsExactGrades() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(101));
    }

    @Test
    void gpa_returnsExactValues() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), 0.0001);
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), 0.0001);
        assertEquals(0.0, calc.gpa(new double[]{40}), 0.0001);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_returnsExactPercentages() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.0, -1, false));
    }
    
    // B2 — Үсгэн дүн, GPA, тэтгэлгийн зааг утгуудыг шалгах тестүүд.

    @Test
    void letterGrade_boundaryValues() {
        assertEquals("A", calc.letterGrade(100));
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));

        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));

        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));

        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
        assertEquals("F", calc.letterGrade(0));
    }

    @Test
    void letterGrade_outsideValidRange() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-0.01));

        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(100.01));
    }

    @Test
    void gpa_allLetterGrades() {
        assertEquals(2.0,
                calc.gpa(new double[]{90, 80, 70, 60, 0}),
                0.0001);

        assertEquals(4.0,
                calc.gpa(new double[]{100, 90}),
                0.0001);

        assertEquals(0.0,
                calc.gpa(new double[]{0, 59.99}),
                0.0001);
    }

    @Test
    void scholarship_boundaryFor100Percent() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.799, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));
        assertEquals(100, calc.scholarship(4.0, 15, false));
    }

    @Test
    void scholarship_boundaryFor70Percent() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.399, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
    }

    @Test
    void scholarship_boundaryFor50Percent() {
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.999, 15, false));
        assertEquals(0, calc.scholarship(0.0, 0, false));
    }

    @Test
    void scholarship_violationAndInvalidBoundaries() {
        assertEquals(0, calc.scholarship(4.0, 15, true));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(-0.001, 15, false));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.001, 15, false));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.8, -1, false));
    } 
}
