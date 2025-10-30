package com.siakad.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testStudentConstructorAndProperties() {
        // Uji Konstruktor Berargumen Penuh
        Student student = new Student("S101", "Ani", "ani@mail.com",
                "TI", 3, 3.5, "ACTIVE");

        // Uji Konstruktor Default
        assertNotNull(new Student());

        // Test Getters & Setters (Instruction Coverage)
        student.setStudentId("S102");
        assertEquals("S102", student.getStudentId());

        student.setName("Budi");
        assertEquals("Budi", student.getName());

        student.setEmail("budi@mail.com");
        assertEquals("budi@mail.com", student.getEmail());

        student.setMajor("RPL");
        assertEquals("RPL", student.getMajor());

        student.setSemester(5);
        assertEquals(5, student.getSemester());

        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());

        student.setAcademicStatus("PROBATION");
        assertEquals("PROBATION", student.getAcademicStatus());
    }

    // Catatan: Jika kelas Student Anda memiliki equals()/hashCode(), tambahkan tes di sini
}