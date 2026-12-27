import org.junit.jupiter.api.Test;
import structures.OurPriorityQueue;

import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;


public class PriorityQueueTest {

    private OurPriorityQueue<Integer> pq;

    public void setUpEmptyQueue() {
        pq = new OurPriorityQueue<>();
    }

    public void setUpQueueWithElements() {
        pq = new OurPriorityQueue<>();
        pq.insert(10);
        pq.insert(20);
        pq.insert(15);
    }

    // isEmpty Tests

    @Test
    public void testIsEmpty_Positive() {
        setUpEmptyQueue();
        assertTrue(pq.isEmpty());
    }

    @Test
    public void testIsEmpty_Negative() {
        setUpQueueWithElements();
        assertFalse(pq.isEmpty());
    }

    @Test
    public void testIsEmpty_Interesting() {
        setUpQueueWithElements();
        pq.extractMax();
        pq.extractMax();
        pq.extractMax();
        assertTrue(pq.isEmpty());
    }

    // size tests

    @Test
    public void testSize_Positive() {
        setUpQueueWithElements();
        assertEquals(3, pq.size());
    }

    @Test
    public void testSize_Negative() {
        setUpEmptyQueue();
        assertEquals(0, pq.size());
    }

    @Test
    public void testSize_Interesting() {
        setUpQueueWithElements();
        pq.insert(5);
        pq.extractMax();
        assertEquals(3, pq.size());
    }

    // insert tests

    @Test
    public void testInsert_Positive() {
        setUpEmptyQueue();
        pq.insert(100);
        assertEquals(1, pq.size());
        assertEquals(Integer.valueOf(100), pq.top());
    }

    @Test
    public void testInsert_Negative() {
        setUpEmptyQueue();
        assertThrows(IllegalArgumentException.class, () -> pq.insert(null));
    }

    @Test
    public void testInsert_Interesting() {
        setUpQueueWithElements();
        pq.insert(25); // this should become the new max
        assertEquals(Integer.valueOf(25), pq.top());
    }

    // extractMax tests

    @Test
    public void testExtractMax_Positive() {
        setUpQueueWithElements();
        assertEquals(Integer.valueOf(20), pq.extractMax());
        assertEquals(2, pq.size());
    }

    @Test
    public void testExtractMax_Negative() {
        setUpEmptyQueue();
        assertThrows(NoSuchElementException.class, () -> pq.extractMax());
    }

    @Test
    public void testExtractMax_Interesting() {
        setUpQueueWithElements();
        pq.insert(25);
        assertEquals(Integer.valueOf(25), pq.extractMax());
        assertEquals(Integer.valueOf(20), pq.extractMax());
    }
    // top tests

    @Test
    public void testTop_Positive() {
        setUpQueueWithElements();
        assertEquals(Integer.valueOf(20), pq.top());
    }

    @Test
    public void testTop_Negative() {
        setUpEmptyQueue();
        assertThrows(NoSuchElementException.class, () -> pq.top());
    }

    @Test
    public void testTop_Interesting() {
        setUpQueueWithElements();
        pq.insert(25);
        assertEquals(Integer.valueOf(25), pq.top());
        // But still hasn’t changed size
        assertEquals(4, pq.size());
    }
}
