package structures;

/**
 * A generic queue interface defining standard queue operations.
 *
 * @param <T> The type of elements stored in the queue.
 */
public interface IQueue<T> {

    /**
     * Adds an element to the rear of the queue.
     *
     * Precondition: The element must not be null.
     * Postcondition: The element is added to the rear of the queue.
     *
     * @param element The element to be enqueued.
     * @return true if the element was successfully enqueued.
     */
    boolean enqueue(T element);

    /**
     * Removes and returns the front element of the queue.
     *
     * Precondition: The queue must not be empty.
     * Postcondition: The front element is removed from the queue.
     *
     * @return The node containing the removed element, or null if the queue is empty.
     */
    Node<T> dequeue();

    /**
     * Returns the front element of the queue without removing it.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return The node containing the front element, or null if the queue is empty.
     */
    Node<T> peek();

    /**
     * Checks if the queue is empty.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return true if the queue is empty; false otherwise.
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return The number of elements currently in the queue.
     */
    int getSize();
}
