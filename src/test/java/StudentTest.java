import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class StudentTest {
    @Test
    //// Happy path: student passes with a score of 95.
    public void testStudentPass() {
        Student student = new Student();
        student.name = "Muruga";
        student.score = 95;
        assertTrue((student.studentTest()));
        assertEquals("A", student.studentScore());
    }

    // Edge case: score is exactly 60
    @Test
    public void testStudentMinPassScore() {
        Student student = new Student();
        student.score = 60;
        assertTrue(student.studentTest());
        assertEquals("P", student.studentScore());
    }

    // Edge case
    @Test
    public void testScoreJustBelowPassing() {
        Student student = new Student();
        student.score = 59;
        assertFalse(student.studentTest());
    }
}

