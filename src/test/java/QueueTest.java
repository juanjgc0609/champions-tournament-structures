import structures.Node;
import structures.OurQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    private OurQueue<Integer> queue;

    public void setUpEmptyQueue() {
        queue = new OurQueue<>();
    }

    public void setUpQueueWithElements() {
        queue = new OurQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
    }

    //Test enqueue
    @Test
    public void testEnqueueInEmptyQueue() {
        setUpEmptyQueue();
        assertTrue(queue.enqueue(100));
        assertEquals(100, queue.peek().getData());
        assertEquals(1, queue.getSize());
    }

    @Test
    public void testEnqueueInNonEmptyQueue() {
        setUpQueueWithElements();
        assertTrue(queue.enqueue(40));
        assertEquals(10, queue.peek().getData());
        assertEquals(4, queue.getSize());
    }

    @Test
    public void testEnqueueMultipleElements() {
        setUpEmptyQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.peek().getData());
        assertEquals(3, queue.getSize());
    }

    //Test dequeue
    @Test
    public void testDequeueFromEmptyQueue() {
        setUpEmptyQueue();
        assertNull(queue.dequeue());
        assertEquals(0, queue.getSize());
    }

    @Test
    public void testDequeueFromNonEmptyQueue() {
        setUpQueueWithElements();
        Node<Integer> dequeued = queue.dequeue();
        assertEquals(10, dequeued.getData());
        assertEquals(20, queue.peek().getData());
        assertEquals(2, queue.getSize());
    }

    @Test
    public void testDequeueUntilEmpty() {
        setUpQueueWithElements();
        assertEquals(10, queue.dequeue().getData());
        assertEquals(20, queue.dequeue().getData());
        assertEquals(30, queue.dequeue().getData());
        assertNull(queue.dequeue());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.getSize());
    }

    //Test peek
    @Test
    public void testPeekEmptyQueue() {
        setUpEmptyQueue();
        assertNull(queue.peek());
    }

    @Test
    public void testPeekNonEmptyQueue() {
        setUpQueueWithElements();
        assertEquals(10, queue.peek().getData());
        assertEquals(3, queue.getSize());
        assertEquals(10, queue.peek().getData());
    }

    @Test
    public void testPeekAfterDequeue() {
        setUpQueueWithElements();
        queue.dequeue();
        assertEquals(20, queue.peek().getData());
        assertEquals(2, queue.getSize());
    }

    //Test isEmpty
    @Test
    public void testIsEmptyInitially() {
        setUpEmptyQueue();
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testIsEmptyAfterEnqueue() {
        setUpEmptyQueue();
        queue.enqueue(10);
        assertFalse(queue.isEmpty());
    }

    @Test
    public void testIsEmptyAfterDequeueAll() {
        setUpQueueWithElements();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        assertTrue(queue.isEmpty());
    }

    //Test size
    @Test
    public void testSizeInitially() {
        setUpEmptyQueue();
        assertEquals(0, queue.getSize());
    }

    @Test
    public void testSizeAfterEnqueue() {
        setUpEmptyQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(2, queue.getSize());
    }

    @Test
    public void testSizeAfterDequeue() {
        setUpQueueWithElements();
        queue.dequeue();
        assertEquals(2, queue.getSize());
    }

    //Test setFront
    @Test
    public void testSetFront() {
        setUpEmptyQueue();
        Node<Integer> newNode = new Node<>(50);
        queue.setFront(newNode);
        assertEquals(50, queue.peek().getData());
    }


    //Test setSize
    @Test
    public void testSetSize() {
        setUpEmptyQueue();
        queue.setSize(5);
        assertEquals(5, queue.getSize());
    }

    //Test edge cases
    @Test
    public void testEnqueueDequeueMultipleTimes() {
        setUpEmptyQueue();
        queue.enqueue(10);
        assertEquals(10, queue.dequeue().getData());
        assertTrue(queue.isEmpty());

        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(20, queue.dequeue().getData());
        assertEquals(30, queue.peek().getData());
        assertEquals(1, queue.getSize());
    }
}
