package structures;

import java.util.NoSuchElementException;

/**
 * Generic interface for a priority queue using Comparable elements.
 *
 * @param <T> The type of elements stored, must implement Comparable.
 */
public interface IPriorityQueue<T extends Comparable<T>> {

    /**
     * Inserts an element into the priority queue.
     *
     * Precondition: element must not be null.
     * Postcondition: element is added and the queue is reordered if needed.
     *
     * @param element The element to be inserted.
     * @throws IllegalArgumentException if the element is null.
     */
    void insert(T element);

    /**
     * Removes and returns the element with the highest priority.
     *
     * @return The highest-priority element.
     * @throws NoSuchElementException if the priority queue is empty.
     */
    T extractMax() throws NoSuchElementException;

    /**
     * Returns the element with the highest priority without removing it.
     *
     * @return The highest-priority element.
     * @throws NoSuchElementException if the priority queue is empty.
     */
    T top() throws NoSuchElementException;

    /**
     * Checks if the priority queue is empty.
     *
     * @return true if the priority queue is empty, false otherwise.
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the priority queue.
     *
     * @return The size of the priority queue.
     */
    int size();
}
