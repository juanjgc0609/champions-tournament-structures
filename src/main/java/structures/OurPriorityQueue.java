package structures;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * Generic Priority Queue implemented using a max binary heap.
 * Elements must implement the Comparable interface to define their priority.
 *
 * @param <T> The type of elements stored in the priority queue.
 */
public class OurPriorityQueue<T extends Comparable<T>> implements IPriorityQueue<T> {
    private ArrayList<T> heap;

    /**
     * Constructs an empty priority queue.
     */
    public OurPriorityQueue() {
        heap = new ArrayList<>();
    }

    /**
     * Returns the index of the parent of the node at index i.
     *
     * @param i Index of the current node.
     * @return Index of the parent node.
     */
    private int parent(int i) {
        return (i - 1) / 2;
    }

    /**
     * Returns the index of the left child of the node at index i.
     *
     * @param i Index of the current node.
     * @return Index of the left child.
     */
    private int left(int i) {
        return 2 * i + 1;
    }

    /**
     * Returns the index of the right child of the node at index i.
     *
     * @param i Index of the current node.
     * @return Index of the right child.
     */
    private int right(int i) {
        return 2 * i + 2;
    }

    /**
     * Maintains the max-heap property by rearranging the heap starting from index i.
     *
     * @param i Index from which to begin heapifying down.
     */
    private void maxHeapify(int i) {
        int l = left(i), r = right(i), largest = i;

        if (l < heap.size() && heap.get(l).compareTo(heap.get(i)) > 0) largest = l;
        if (r < heap.size() && heap.get(r).compareTo(heap.get(largest)) > 0) largest = r;

        if (largest != i) {
            swap(i, largest);
            maxHeapify(largest);
        }
    }

    /**
     * Swaps the elements at indices i and j.
     *
     * @param i First index.
     * @param j Second index.
     */
    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }


    @Override

    /**
     * Inserts a new element into the priority queue.
     *
     * Precondition: The element must not be null.
     * Postcondition: The element is inserted and the heap is reordered to maintain max-heap property.
     *
     * @param value The element to insert.
     * @throws IllegalArgumentException if value is null.
     */
    public void insert(T value) {
        if (value == null) throw new IllegalArgumentException("Value cannot be null");
        heap.add(value);
        int i = heap.size() - 1;
        while (i > 0 && heap.get(parent(i)).compareTo(heap.get(i)) < 0) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    @Override

    /**
     * Removes and returns the element with the highest priority (maximum).
     *
     * Precondition: The heap must not be empty.
     * Postcondition: The root element is removed and the heap is reordered.
     *
     * @return The element with the highest priority.
     * @throws NoSuchElementException if the priority queue is empty.
     */
    public T extractMax() {
        if (heap.isEmpty()) throw new NoSuchElementException("Priority queue is empty");

        T max = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            maxHeapify(0);
        }
        return max;
    }

    @Override

    /**
     * Checks if the priority queue is empty.
     *
     * @return true if the queue is empty; false otherwise.
     */
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    @Override

    /**
     * Returns the number of elements in the priority queue.
     *
     * @return The current size of the queue.
     */
    public int size() {
        return heap.size();
    }

    @Override

    /**
     * Returns the element with the highest priority without removing it.
     *
     * @return The highest-priority element.
     * @throws NoSuchElementException if the priority queue is empty.
     */
    public T top() {
        if (heap.isEmpty()) throw new NoSuchElementException("Priority queue is empty");
        return heap.get(0);
    }
}
