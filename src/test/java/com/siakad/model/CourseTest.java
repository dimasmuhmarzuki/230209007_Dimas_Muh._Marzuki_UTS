package com.siakad.model;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void testCourseConstructorAndProperties() {
        Course course = new Course("C201", "Matematika", 4, 30, 10, "Dosen C");

        // Konstruktor default
        assertNotNull(new Course(), "Konstruktor default harus berhasil.");

        course.setCourseCode("C202");
        assertEquals("C202", course.getCourseCode());

        course.setCourseName("Algoritma");
        assertEquals("Algoritma", course.getCourseName());

        course.setCredits(3);
        assertEquals(3, course.getCredits());

        course.setCapacity(45);
        assertEquals(45, course.getCapacity());

        course.setEnrolledCount(25);
        assertEquals(25, course.getEnrolledCount());

        course.setLecturer("Dosen B");
        assertEquals("Dosen B", course.getLecturer());

        List<String> prasyarat = List.of("P1", "P2");
        course.setPrerequisites(prasyarat);
        assertEquals(2, course.getPrerequisites().size());
        assertNotNull(course.getPrerequisites());
    }

    /**
     * ✅ Mencakup semua cabang di addPrerequisite():
     * - prerequisites == null (blok IF)
     * - prerequisites != null (blok ELSE)
     * - parameter null & kosong (tidak menambah)
     */
    @Test
    void testAddPrerequisite_AllBranches() throws Exception {
        Course course = new Course();

        // (1) prerequisites masih null → masuk blok IF
        Field field = Course.class.getDeclaredField("prerequisites");
        field.setAccessible(true);
        field.set(course, null);
        course.addPrerequisite("P1"); // IF branch
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("P1", course.getPrerequisites().get(0));

        // (2) prerequisites sudah tidak null → masuk blok ELSE
        course.addPrerequisite("P2"); // ELSE branch
        assertEquals(2, course.getPrerequisites().size());
        assertEquals("P2", course.getPrerequisites().get(1));

        // (3) parameter null → tidak menambah apa pun
        course.addPrerequisite(null);
        assertEquals(2, course.getPrerequisites().size(), "Null input tidak boleh menambah data.");

        // (4) parameter kosong → tidak menambah apa pun
        course.addPrerequisite("");
        assertEquals(2, course.getPrerequisites().size(), "Input kosong tidak boleh menambah data.");
    }

    /**
     * ✅ Mencakup seluruh cabang di getPrerequisites():
     * - prerequisites == null (inisialisasi baru)
     * - prerequisites != null (langsung return)
     */
    @Test
    void testGetPrerequisites_Branches() throws Exception {
        Course course = new Course();

        // (1) prerequisites null → terinisialisasi baru
        Field field = Course.class.getDeclaredField("prerequisites");
        field.setAccessible(true);
        field.set(course, null);
        List<String> list1 = course.getPrerequisites();
        assertNotNull(list1);
        assertTrue(list1.isEmpty(), "Ketika null, harus inisialisasi list baru kosong.");

        // (2) prerequisites sudah ada → langsung dikembalikan
        List<String> existing = new ArrayList<>();
        existing.add("Existing");
        field.set(course, existing);
        List<String> list2 = course.getPrerequisites();
        assertSame(existing, list2, "Jika sudah ada, harus mengembalikan list yang sama.");
        assertEquals(1, list2.size());
    }

    /**
     * ✅ Tes konsistensi logika addPrerequisite()
     * ketika dipanggil berulang.
     */
    @Test
    void testMultipleAddPrerequisiteCalls() {
        Course course = new Course();
        course.addPrerequisite("P3");
        course.addPrerequisite("P4");
        course.addPrerequisite("P5");

        assertEquals(3, course.getPrerequisites().size(), "Jumlah prasyarat harus 3.");
        assertTrue(course.getPrerequisites().contains("P4"), "List harus berisi P4.");
    }

    @Test
    void testPrerequisiteWhenListExists() {
        Course course = new Course();
        ArrayList<String> prerequisites = new ArrayList<>();
        prerequisites.add("P1");
        prerequisites.add("P2");
        course.setPrerequisites(prerequisites);

        assertEquals(3, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("P1"));
        assertTrue(course.getPrerequisites().contains("P2"));
    }

    @Test
    void testPrerequisiteWhenListNull() {
        Course course = new Course();
        course.setPrerequisites(null);
        course.addPrerequisite("P1");

        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("P1"));
    }
}
