package structures;


/**
 * A generic queue implementation.
 *
 * Precondition: None.
 * Postcondition: Provides standard queue operations such as enqueue, dequeue, peek, and checks for emptiness.
 *
 * @param <T> The type of elements stored in the queue.
 */
public class OurQueue<T> implements IQueue<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;


    /**
     * Initializes an empty queue.
     *
     * Precondition: None.
     * Postcondition: The queue is created with front and rear set to null and size set to 0.
     */
    public OurQueue() {
        front = null;
        rear = null;
        size = 0;
    }


    /**
     * Inserts a new element at the rear of the queue.
     *
     * Precondition: The element must not be null.
     * Postcondition: The element is added to the rear of the queue, and the size is incremented by one.
     *
     * @param element The element to be added to the queue.
     * @return true if the element is successfully added.
     */
    public boolean enqueue(T element) {
        Node<T> newNode = new Node<>(element);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }

        size++;
        return true;
    }


    /**
     * Removes and returns the front element of the queue.
     *
     * Precondition: The queue must not be empty.
     * Postcondition: The front element is removed from the queue, and the size is decremented by one.
     * If the queue becomes empty, rear is also set to null.
     *
     * @return The node containing the removed element, or null if the queue was empty.
     */
    public Node<T> dequeue() {
        if (isEmpty()) {
            return null;
        }

        Node<T> temp = front;
        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        size--;
        return temp;
    }


    /**
     * Returns the front element of the queue without removing it.
     *
     * Precondition: None.
     * Postcondition: The front element remains unchanged.
     *
     * @return The node at the front of the queue, or null if the queue is empty.
     */
    public Node<T> peek() {
        return front;
    }


    /**
     * Checks whether the queue is empty.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return true if the queue is empty; false otherwise.
     */
    public boolean isEmpty() {
        return front == null;
    }


    /**
     * Sets the front node of the queue.
     *
     * Precondition: None.
     * Postcondition: The front of the queue is updated to the given node.
     *
     * @param front The new front node.
     */
    public void setFront(Node<T> front) {
        this.front = front;
    }


    /**
     * Returns the number of elements in the queue.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return The number of elements currently in the queue.
     */
    public int getSize() {
        return size;
    }


    /**
     * Sets the size of the queue.
     *
     * Precondition: The size must be non-negative.
     * Postcondition: The size attribute of the queue is updated to the given value.
     *
     * @param size The new size of the queue.
     */
    public void setSize(int size) {
        this.size = size;
    }


    /**
     * Returns a string representation of the queue.
     *
     * Precondition: None.
     * Postcondition: No change to the queue.
     *
     * @return A string listing all the elements in the queue from front to rear.
     */
    @Override
    public String toString() {
        String result = "Queue: [";
        Node<T> current = front;

        while (current != null) {
            result += current.getData();
            if (current.getNext() != null) {
                result += ", ";
            }
            current = current.getNext();
        }

        result += "]";
        return result;
    }
}