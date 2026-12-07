package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoxTest {

    @Test
    public void testBoxDifferentTypes(){
        Box<String> b1 = new Box<>("Hello"); // Create box objects
        Box<Integer> b2 = new Box<>(20);

        // Test getters of our value
        assertEquals("Hello", b1.get());
        assertEquals(20, b2.get());

        // Change values with setters
        b1.set("Bye");
        b2.set(-20);

        // Test new values with getters
        assertEquals("Bye", b1.get());
        assertEquals(-20, b2.get());

        // В комменте надо было привести одну некомпилируемую строку
        // Box<String> b1 = new Box<>(12);
    }
}
