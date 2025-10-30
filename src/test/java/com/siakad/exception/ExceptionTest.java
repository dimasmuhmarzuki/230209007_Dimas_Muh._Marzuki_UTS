package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ✅ Unit test untuk memastikan semua custom exception:
 * - Dapat dibuat instance menggunakan konstruktor (String message)
 * - Menyimpan pesan dengan benar
 * - Merupakan turunan dari Throwable (Exception)
 */
public class ExceptionTest {

    @Test
    void testAllExceptions_WithMessage() {
        String message = "Test Message";

        CourseFullException e1 = new CourseFullException(message);
        CourseNotFoundException e2 = new CourseNotFoundException(message);
        EnrollmentException e3 = new EnrollmentException(message);
        PrerequisiteNotMetException e4 = new PrerequisiteNotMetException(message);
        StudentNotFoundException e5 = new StudentNotFoundException(message);

        // Pastikan semua objek berhasil dibuat dan pesan tersimpan
        assertAll(
                () -> assertEquals(message, e1.getMessage(), "CourseFullException message mismatch"),
                () -> assertEquals(message, e2.getMessage(), "CourseNotFoundException message mismatch"),
                () -> assertEquals(message, e3.getMessage(), "EnrollmentException message mismatch"),
                () -> assertEquals(message, e4.getMessage(), "PrerequisiteNotMetException message mismatch"),
                () -> assertEquals(message, e5.getMessage(), "StudentNotFoundException message mismatch")
        );
    }

    @Test
    void testAllExceptions_AreThrowable() {
        assertAll(
                () -> assertTrue(Throwable.class.isAssignableFrom(CourseFullException.class)),
                () -> assertTrue(Throwable.class.isAssignableFrom(CourseNotFoundException.class)),
                () -> assertTrue(Throwable.class.isAssignableFrom(EnrollmentException.class)),
                () -> assertTrue(Throwable.class.isAssignableFrom(PrerequisiteNotMetException.class)),
                () -> assertTrue(Throwable.class.isAssignableFrom(StudentNotFoundException.class))
        );
    }
}
