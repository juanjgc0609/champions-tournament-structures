import model.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import structures.OurStack;

import static org.junit.Assert.*;


public class StackTest {

    private OurStack stack;

    public void setUpEmptyStack() {
        stack = new OurStack();
    }

    public void setUpStackWithElements() {
        stack = new OurStack();
        stack.push("A");
        stack.push("B");
        stack.push("C");
    }

    //Test isEmpty

    @Test
    public void testStackIsEmpty() {
        setUpEmptyStack();
        assertEquals(true, stack.isEmpty());
        assertEquals(0, stack.getSize());
    }

    @Test
    public void testStackIsNotEmpty() {
        setUpStackWithElements();
        assertEquals(false, stack.isEmpty());
        assertEquals(3, stack.getSize());
    }


    //Test push

    @Test
    public void testPushEmptyStack() {
        setUpEmptyStack();
        assertEquals("A", stack.push("A"));
        assertEquals("A", stack.top());
        assertEquals(1, stack.getSize());
    }

    @Test
    public void testPushNullElement() {
        setUpStackWithElements();
        assertNull(stack.push(null));
        assertEquals(3, stack.getSize());
    }

    @Test
    public void testPushTwoElements() {
        setUpStackWithElements();
        assertEquals("D", stack.push("D"));
        assertEquals("E", stack.push("E"));
        assertEquals(5, stack.getSize());

    }

    //Test pop


    @Test
    public void testPopElement() {
        setUpStackWithElements();
        assertEquals("C", stack.pop());
        assertEquals(2, stack.getSize());
    }

    @Test
    public void testPopEmptyStack() {
        setUpEmptyStack();
        assertNull(stack.pop());
        assertEquals(0, stack.getSize());
    }

    @Test
    public void testPopAllElements() {
        setUpStackWithElements();
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.getSize());
    }

    //Test top

    @Test
    public void testTopEmptyStack() {
        setUpEmptyStack();
        assertNull(stack.top());
    }

    @Test
    public void testTopStackWithElements() {
        setUpStackWithElements();
        assertEquals("C", stack.top());
    }

    @Test
    public void testChangeTopElement() {
        setUpStackWithElements();
        assertEquals("C", stack.top());
        stack.push("D");
        assertEquals("D", stack.top());
        assertEquals(4, stack.getSize());
    }

}
