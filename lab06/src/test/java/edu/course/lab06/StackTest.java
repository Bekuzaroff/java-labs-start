package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    public void testStackWork(){
        Stack<Integer> my_stack = new Stack<>();

        assertThrows(NoSuchElementException.class, my_stack::peek); // test exception on empty stack

        my_stack.push(1);
        my_stack.push(2);
        my_stack.push(3);

        assertEquals(3, my_stack.pop()); // pop() returns and deletes the last element
        assertEquals(2, my_stack.peek()); // peek() only returns the last element
        assertEquals(2, my_stack.size()); // size() returns 2 because we removed 3

        assertFalse(my_stack.isEmpty()); // isEmpty() returns false, the size > 0
    }
}
