package structures;

/**
 * A generic stack interface defining standard stack operations.
 *
 * @param <T> The type of elements stored in the stack.
 */
public interface IStack<T> {

    /**
     * Pushes an element onto the top of the stack.
     *
     * Precondition: The element must not be null.
     * Postcondition: The element is added to the top of the stack.
     *
     * @param element The element to be pushed onto the stack.
     * @return The element that was pushed.
     */
    T push(T element);

    /**
     * Removes and returns the top element of the stack.
     *
     * Precondition: The stack must not be empty.
     * Postcondition: The top element is removed from the stack.
     *
     * @return The element that was removed, or null if the stack is empty.
     */
    T pop();

    /**
     * Returns the top element of the stack without removing it.
     *
     * Precondition: None.
     * Postcondition: No change to the stack.
     *
     * @return The top element, or null if the stack is empty.
     */
    T top();

    /**
     * Checks if the stack is empty.
     *
     * Precondition: None.
     * Postcondition: No change to the stack.
     *
     * @return true if the stack is empty; false otherwise.
     */
    boolean isEmpty();
}

