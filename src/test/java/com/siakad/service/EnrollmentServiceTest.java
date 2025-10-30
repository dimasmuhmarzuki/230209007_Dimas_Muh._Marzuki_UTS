package com.siakad.service;
import com.siakad.model.*;
import com.siakad.repository.StudentRepository;
import com.siakad.repository.CourseRepository;
import com.siakad.exception.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Stub interface sesuai kebutuhan validasi SKS
interface IGradeCalculator {
    double calculateGPA(List<CourseGrade> grades);
    int calculateMaxCredits(double gpa);
}

public class EnrollmentServiceTest {

    @Mock private StudentRepository mockStudentRepository;
    @Mock private CourseRepository mockCourseRepository;
    @Mock private NotificationService mockNotificationService;
    @Mock private IGradeCalculator mockCalculator;

    @InjectMocks private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Utilitas untuk set field private tanpa ubah konstruktor/method
    private void setField(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(obj, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ✅ TEST 1: Student not found
    @Test
    void testEnrollCourse_StudentNotFound() {
        when(mockStudentRepository.findById("S001")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () -> {
            enrollmentService.enrollCourse("S001", "CS101");
        });
    }

    // ✅ TEST 2: Student suspended
    @Test
    void testEnrollCourse_StudentSuspended() {
        Student student = new Student();
        setField(student, "academicStatus", "SUSPENDED");
        when(mockStudentRepository.findById("S001")).thenReturn(student);

        assertThrows(EnrollmentException.class, () -> {
            enrollmentService.enrollCourse("S001", "CS101");
        });
    }

    // ✅ TEST 3: Course not found
    @Test
    void testEnrollCourse_CourseNotFound() {
        Student student = new Student();
        setField(student, "academicStatus", "ACTIVE");

        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> {
            enrollmentService.enrollCourse("S001", "CS101");
        });
    }

    // ✅ TEST 4: Course full
    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student();
        setField(student, "academicStatus", "ACTIVE");
        Course course = new Course();
        setField(course, "capacity", 30);
        setField(course, "enrolledCount", 30);

        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(course);

        assertThrows(CourseFullException.class, () -> {
            enrollmentService.enrollCourse("S001", "CS101");
        });
    }

    // ✅ TEST 5: Prerequisite not met
    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student();
        setField(student, "academicStatus", "ACTIVE");
        Course course = new Course();
        setField(course, "capacity", 30);
        setField(course, "enrolledCount", 10);

        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(mockCourseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () -> {
            enrollmentService.enrollCourse("S001", "CS101");
        });
    }

    // ✅ TEST 6: Enroll success (semua valid)
    @Test
    void testEnrollCourse_Success() {
        Student student = new Student();
        setField(student, "academicStatus", "ACTIVE");
        setField(student, "email", "ani@mail.com");
        Course course = new Course();
        setField(course, "courseCode", "CS101");
        setField(course, "courseName", "Algoritma");
        setField(course, "capacity", 30);
        setField(course, "enrolledCount", 10);
        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(mockCourseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);
        Enrollment result = enrollmentService.enrollCourse("S001", "CS101");
        assertNotNull(result);
        assertEquals("S001", result.getStudentId());
        assertEquals("CS101", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());
        verify(mockCourseRepository).update(course);
        verify(mockNotificationService).sendEmail(
                eq("ani@mail.com"),
                eq("Enrollment Confirmation"),
                contains("Algoritma")
        );
    }

    // ✅ TEST 7: validateCreditLimit - within limit
    @Test
    void testValidateCreditLimit_WithinLimit() {
        Student student = new Student();
        setField(student, "studentId", "S001");
        setField(student, "gpa", 3.5);

        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCalculator.calculateMaxCredits(3.5)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("S001", 18);
        assertTrue(result);
    }

    // ✅ TEST 8: validateCreditLimit - exceeded
    @Test
    void testValidateCreditLimit_Exceeded() {
        Student student = new Student();
        setField(student, "studentId", "S001");
        setField(student, "gpa", 2.0);

        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCalculator.calculateMaxCredits(2.0)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("S001", 24);
        assertFalse(result);
    }

    // ✅ TEST 9: validateCreditLimit - student not found
    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(mockStudentRepository.findById("S001")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () -> {
            enrollmentService.validateCreditLimit("S001", 20);
        });
    }

    // ✅ TEST 10: dropCourse success
    @Test
    void testDropCourse_Success() {
        Student student = new Student();
        setField(student, "email", "ani@mail.com");
        Course course = new Course();
        setField(course, "courseName", "Algoritma");
        setField(course, "enrolledCount", 10);
        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(course);

        enrollmentService.dropCourse("S001", "CS101");

        verify(mockCourseRepository).update(course);
        verify(mockNotificationService).sendEmail(
                eq("ani@mail.com"),
                eq("Course Drop Confirmation"),
                contains("Algoritma")
        );
    }

    // ✅ TEST 11: dropCourse - student not found
    @Test
    void testDropCourse_StudentNotFound() {
        when(mockStudentRepository.findById("S001")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () -> {
            enrollmentService.dropCourse("S001", "CS101");
        });
    }

    // ✅ TEST 12: dropCourse - course not found
    @Test
    void testDropCourse_CourseNotFound() {
        Student student = new Student();
        when(mockStudentRepository.findById("S001")).thenReturn(student);
        when(mockCourseRepository.findByCourseCode("CS101")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> {
            enrollmentService.dropCourse("S001", "CS101");
        });
    }
}
