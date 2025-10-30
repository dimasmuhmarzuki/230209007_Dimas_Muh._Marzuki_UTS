package com.siakad.model;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    /**
     * ✅ Tes konstruktor default + semua setter & getter
     */
    @Test
    void testEnrollmentConstructorAndProperties() {
        LocalDateTime nowStub = LocalDateTime.of(2025, 1, 1, 10, 0);

        Enrollment enrollment = new Enrollment();
        assertNotNull(enrollment, "Konstruktor default harus berhasil membuat objek Enrollment.");

        enrollment.setEnrollmentId("E100");
        assertEquals("E100", enrollment.getEnrollmentId());

        enrollment.setStudentId("S200");
        assertEquals("S200", enrollment.getStudentId());

        enrollment.setCourseCode("C300");
        assertEquals("C300", enrollment.getCourseCode());

        enrollment.setEnrollmentDate(nowStub);
        assertEquals(nowStub, enrollment.getEnrollmentDate());

        enrollment.setStatus("APPROVED");
        assertEquals("APPROVED", enrollment.getStatus());
    }

    /**
     * ✅ Tes konstruktor berparameter
     * Tujuan: memastikan semua field diinisialisasi dengan benar
     */
    @Test
    void testEnrollmentParameterizedConstructor() {
        LocalDateTime date = LocalDateTime.of(2025, 2, 15, 9, 30);

        Enrollment enrollment = new Enrollment(
                "E001",
                "S001",
                "C001",
                date,
                "ACTIVE"
        );

        assertEquals("E001", enrollment.getEnrollmentId());
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("C001", enrollment.getCourseCode());
        assertEquals(date, enrollment.getEnrollmentDate());
        assertEquals("ACTIVE", enrollment.getStatus());
    }

    /**
     * ✅ Tes tambahan: nilai null dan perubahan status
     */
    @Test
    void testEnrollmentNullAndStatusChange() {
        Enrollment enrollment = new Enrollment();

        String previousStatus = "PENDING";
        enrollment.setStatus(previousStatus);
        assertEquals("PENDING", enrollment.getStatus());

        enrollment.setStatus("CANCELLED");
        assertNotEquals(previousStatus, enrollment.getStatus());

        enrollment.setEnrollmentDate(null);
        assertNull(enrollment.getEnrollmentDate(), "Tanggal pendaftaran boleh null tanpa error.");

        enrollment.setStudentId(null);
        assertNull(enrollment.getStudentId());
    }

    /**
     * ✅ Tes mock manual sederhana (tanpa Mockito)
     */
    @Test
    void testEnrollmentMockSimulation() {
        class EnrollmentMock {
            String mockId = "E999";
            String mockCourse = "C555";
        }

        EnrollmentMock mock = new EnrollmentMock();
        Enrollment enrollment = new Enrollment();

        enrollment.setEnrollmentId(mock.mockId);
        enrollment.setCourseCode(mock.mockCourse);

        assertEquals("E999", enrollment.getEnrollmentId());
        assertEquals("C555", enrollment.getCourseCode());
    }
}
