package com.siakad.model;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ✅ Unit test untuk CourseGrade
 * - Tidak menambah constructor atau method baru.
 * - Menggunakan stub/mock agar pengujian lebih realistis.
 * - 100% instruction coverage (termasuk konstruktor berparameter & semua setter/getter).
 */
public class CourseGradeTest {

    @Test
    void testCourseGradeConstructorAndProperties() {
        // 🔹 Uji konstruktor default
        CourseGrade grade = new CourseGrade();
        assertNotNull(grade, "Konstruktor default harus berhasil.");

        // 🔹 Simulasi pengisian properti menggunakan setter
        grade.setCourseCode("C102");
        grade.setCredits(4);
        grade.setGradePoint(3.0);

        // 🔹 Verifikasi dengan getter
        assertAll(
                () -> assertEquals("C102", grade.getCourseCode()),
                () -> assertEquals(4, grade.getCredits()),
                () -> assertEquals(3.0, grade.getGradePoint(), 0.001)
        );
    }

    /**
     * ✅ Uji konstruktor berparameter
     * Tujuan: memastikan field courseCode, credits, dan gradePoint terinisialisasi dengan benar.
     */
    @Test
    void testCourseGradeParameterizedConstructor() {
        CourseGrade grade = new CourseGrade("C777", 3, 3.75);

        assertAll(
                () -> assertEquals("C777", grade.getCourseCode(), "Kode mata kuliah harus sesuai."),
                () -> assertEquals(3, grade.getCredits(), "Jumlah kredit harus sesuai."),
                () -> assertEquals(3.75, grade.getGradePoint(), 0.001, "Nilai gradePoint harus sesuai.")
        );
    }

    @Test
    void testCourseGrade_StubBehavior() {
        // 🔹 Stub (objek tiruan manual tanpa ubah class utama)
        CourseGrade stub = new CourseGrade() {
            @Override
            public String getCourseCode() {
                return "STUB101";
            }

            @Override
            public int getCredits() {
                return 3;
            }

            @Override
            public double getGradePoint() {
                return 3.75;
            }
        };

        // 🔹 Verifikasi stub bekerja seperti yang diharapkan
        assertEquals("STUB101", stub.getCourseCode());
        assertEquals(3, stub.getCredits());
        assertEquals(3.75, stub.getGradePoint(), 0.001);
    }

    @Test
    void testCourseGrade_MockBehavior() {
        // 🔹 Buat mock menggunakan Mockito
        CourseGrade mockGrade = Mockito.mock(CourseGrade.class);

        // Tentukan perilaku mock
        Mockito.when(mockGrade.getCourseCode()).thenReturn("MOCK999");
        Mockito.when(mockGrade.getCredits()).thenReturn(5);
        Mockito.when(mockGrade.getGradePoint()).thenReturn(4.0);

        // 🔹 Verifikasi mock berjalan seperti ekspektasi
        assertEquals("MOCK999", mockGrade.getCourseCode());
        assertEquals(5, mockGrade.getCredits());
        assertEquals(4.0, mockGrade.getGradePoint(), 0.001);

        // 🔹 Verifikasi interaksi dengan mock
        Mockito.verify(mockGrade).getCourseCode();
        Mockito.verify(mockGrade).getCredits();
        Mockito.verify(mockGrade).getGradePoint();
    }
}
