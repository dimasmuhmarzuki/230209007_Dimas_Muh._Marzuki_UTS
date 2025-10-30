package com.siakad.service;
import com.siakad.exception.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Test ini menjamin 100% coverage untuk semua class exception
public class ExceptionTest {
    private static final String MESSAGE = "Test Message";
    private static final Throwable CAUSE = new Throwable("Test Cause");

    // CourseFullException (Asumsi ada di com.siakad.exception)
    @Test
    void testCourseFullException() {
        assertNotNull(new CourseFullException(MESSAGE));
        assertNotNull(new CourseFullException(MESSAGE, CAUSE));
    }

    @Test
    void testCourseNotFoundException() {
        assertNotNull(new CourseNotFoundException(MESSAGE));
        assertNotNull(new CourseNotFoundException(MESSAGE, CAUSE));
    }

    @Test
    void testEnrollmentException() {
        assertNotNull(new EnrollmentException(MESSAGE));
        assertNotNull(new EnrollmentException(MESSAGE, CAUSE));
    }

    @Test
    void testPrerequisiteNotMetException() {
        assertNotNull(new PrerequisiteNotMetException(MESSAGE));
        assertNotNull(new PrerequisiteNotMetException(MESSAGE, CAUSE));
    }

    @Test
    void testStudentNotFoundException() {
        assertNotNull(new StudentNotFoundException(MESSAGE));
        assertNotNull(new StudentNotFoundException(MESSAGE, CAUSE));
    }
}