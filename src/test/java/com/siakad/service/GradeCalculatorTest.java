package com.siakad.service;
import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();

    // ✅ Helper method untuk membuat CourseGrade
    private CourseGrade createCourseGrade(String code, int credits, String gradeLetter) {
        CourseGrade cg = new CourseGrade();
        cg.setCourseCode(code);
        cg.setCredits(credits);
        cg.setGradePoint(convertLetterToPoint(gradeLetter));
        return cg;
    }

    private double convertLetterToPoint(String letter) {
        switch (letter.toUpperCase()) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }
    // --- A. Unit Test: Perhitungan IPK ---
    @Test
    void testCalculateGPA_StandardScenario() {
        List<CourseGrade> grades = List.of(
                createCourseGrade("CS101", 3, "A"),
                createCourseGrade("MA102", 3, "B"),
                createCourseGrade("PH103", 2, "C")
        );
        double gpa = calculator.calculateGPA(grades);
        assertEquals(3.12, gpa, 0.01,
                "IPK harus dihitung dengan benar (dibulatkan 2 desimal).");
    }

    @Test
    void testCalculateGPA_EmptyGrades_ReturnsZero() {
        double gpa = calculator.calculateGPA(List.of());
        assertEquals(0.0, gpa, "Jika daftar nilai kosong, IPK = 0.0");
    }

    @Test
    void testCalculateGPA_NullList_ReturnsZero() {
        double gpa = calculator.calculateGPA(null);
        assertEquals(0.0, gpa, "Jika daftar nilai null, IPK = 0.0");
    }

    @Test
    void testCalculateGPA_InvalidGradePoint_ThrowsException() {
        CourseGrade invalid = new CourseGrade();
        invalid.setCourseCode("XX999");
        invalid.setCredits(3);
        invalid.setGradePoint(5.0); // tidak valid
        List<CourseGrade> grades = List.of(invalid);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGPA(grades),
                "GradePoint > 4.0 harus lempar IllegalArgumentException");
    }

    @Test
    void testCalculateGPA_NoCredits_ReturnsZero() {
        CourseGrade grade = new CourseGrade();
        grade.setCourseCode("CS101");
        grade.setCredits(0);
        grade.setGradePoint(4.0);
        List<CourseGrade> grades = List.of(grade);
        assertEquals(0.0, calculator.calculateGPA(grades), 0.0,
                "Jika total kredit = 0, hasil IPK harus 0.0");
    }

    @Test
    void testCalculateGPA_RoundingTwoDecimals() {
        List<CourseGrade> grades = List.of(
                createCourseGrade("CS101", 3, "A"),
                createCourseGrade("MA102", 3, "B"),
                createCourseGrade("EN201", 3, "C")
        );
        double gpa = calculator.calculateGPA(grades);
        assertEquals(3.00, gpa, 0.001, "IPK harus dibulatkan ke 2 desimal");
    }

    // --- B. Unit Test: Status Akademik ---
    @Test
    void testDetermineAcademicStatus_Semester1_Active() {
        String status = calculator.determineAcademicStatus(2.5, 1);
        assertEquals("ACTIVE", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester1_Probation() {
        String status = calculator.determineAcademicStatus(1.8, 1);
        assertEquals("PROBATION", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Active() {
        String status = calculator.determineAcademicStatus(2.3, 3);
        assertEquals("ACTIVE", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Probation() {
        String status = calculator.determineAcademicStatus(2.1, 3);
        assertEquals("PROBATION", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Suspended() {
        String status = calculator.determineAcademicStatus(1.5, 3);
        assertEquals("SUSPENDED", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Active() {
        String status = calculator.determineAcademicStatus(3.0, 6);
        assertEquals("ACTIVE", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Probation() {
        String status = calculator.determineAcademicStatus(2.2, 5);
        assertEquals("PROBATION", status);
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Suspended() {
        String status = calculator.determineAcademicStatus(1.9, 5);
        assertEquals("SUSPENDED", status);
    }

    @Test
    void testDetermineAcademicStatus_InvalidGpa_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.determineAcademicStatus(4.5, 2),
                "GPA > 4.0 harus lempar exception");
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.determineAcademicStatus(3.0, 0),
                "Semester < 1 harus lempar exception");
    }

    // --- C. Unit Test: Hitung SKS Maksimal ---
    @Test
    void testCalculateMaxCredits_HighGPA_Returns24() {
        assertEquals(24, calculator.calculateMaxCredits(3.2),
                "IPK >= 3.0 → 24 SKS");
    }

    @Test
    void testCalculateMaxCredits_MidGPA_Returns21() {
        assertEquals(21, calculator.calculateMaxCredits(2.7),
                "IPK 2.5–2.99 → 21 SKS");
    }

    @Test
    void testCalculateMaxCredits_LowGPA_Returns18() {
        assertEquals(18, calculator.calculateMaxCredits(2.2),
                "IPK 2.0–2.49 → 18 SKS");
    }

    @Test
    void testCalculateMaxCredits_VeryLowGPA_Returns15() {
        assertEquals(15, calculator.calculateMaxCredits(1.9),
                "IPK < 2.0 → 15 SKS");
    }

    @Test
    void testCalculateMaxCredits_InvalidNegativeGpa_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateMaxCredits(-1.0),
                "GPA negatif harus lempar IllegalArgumentException");
    }

    @Test
    void testCalculateMaxCredits_TooHighGpa_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateMaxCredits(5.0),
                "GPA > 4.0 harus lempar IllegalArgumentException");
    }
}
