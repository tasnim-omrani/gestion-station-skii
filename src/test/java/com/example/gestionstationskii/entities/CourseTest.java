package com.example.gestionstationskii.entities;

import com.example.gestionstationskii.entities.Support;
import com.example.gestionstationskii.entities.TypeCourse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

// Use the 'test' profile to load application-test.properties (H2 DB)
@SpringBootTest
@ActiveProfiles("test")
class CourseTest {

    /**
     * Test to ensure the application context loads successfully.
     * Since we are using @ActiveProfiles("test"), this test confirms
     * that the context can initialize using the in-memory H2 database
     * defined in src/test/resources/application-test.properties.
     */
    @Test
    void contextLoads() {
        // This test will pass if the Spring application context starts successfully.
    }

    /**
     * Test for Lombok's AllArgsConstructor and standard getters/setters.
     */
    @Test
    void testAllArgsConstructorAndGetters() {
        // 1. Arrange: Create a Course object using the AllArgsConstructor
        Course course = new Course(
                1L,
                5,
                TypeCourse.COLLECTIVE_CHILDREN,
                Support.SNOWBOARD,
                150.0f,
                60,
                null // registrations set is initially null or empty
        );

        // 2. Assert: Verify all getters return the expected values
        assertNotNull(course);
        assertEquals(1L, course.getNumCourse(), "numCourse getter failed.");
        assertEquals(5, course.getLevel(), "level getter failed.");
        assertEquals(Support.SNOWBOARD, course.getSupport(), "support getter failed.");
        assertEquals(150.0f, course.getPrice(), 0.001, "price getter failed.");
        assertEquals(60, course.getTimeSlot(), "timeSlot getter failed.");
    }
}
