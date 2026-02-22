package test;
import main.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.*;

public class StackTest {
    @Test
    public void createStack() {
        Stack stack = new Stack(5, new int[] {1,2,3,4,5});
        Stack stack2 = new Stack(5);

        for (int i = 1; i < 6; i++) {
            stack2.push(i);
        }

        System.out.println(stack);
        System.out.println(stack2);

        assertTrue(stack.equals(stack2));
    }

    @Test
    public void peek() {
        Stack stack = new Stack(2);
        stack.push(2);
        assertEquals(2, stack.peek());
    }

    @Test
    public void size() {
        Stack stack = new Stack(10);
        assertEquals(10, stack.size());
    }

    @Test
    public void push() {
        Stack stack = new Stack(2);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack);
        assertEquals(4, stack.size());
    }
    // test
    @Test
    public void pop() {
        Stack stack = new Stack(8);
        for (int i = 0; i < 8; i++) {
            stack.push(i);
        }
        System.out.println(stack);
        for (int i = 0; i < 6; i++) {
            stack.pop();
        }
        assertEquals(2, stack.size());
    }

    @Test
    public void underflow() {
        Stack stack = new Stack(5);
        boolean caught = false;
        try {stack.pop();}
        catch (StackUnderflow e) {
            caught = true;
        }
        finally {
            assertTrue(caught);
        }
    }
}
