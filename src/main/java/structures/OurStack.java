package structures;


/**
 * A generic stack implementation.
 *
 * Precondition: None.
 * Postcondition: Provides standard stack operations such as push, pop, top, and checks for emptiness.
 *
 * @param <T> The type of elements stored in the stack.
 */
public class OurStack<T> implements IStack<T> {
    private Node<T> top;
    private int size;


    /**
     * Initializes an empty stack.
     *
     * Precondition: None.
     * Postcondition: The stack is created with top set to null and size set to 0.
     */
    public OurStack(){
        top = null;
        size = 0;
    }


    /**
     * Pushes a new element onto the top of the stack.
     *
     * Precondition: The element must not be null.
     * Postcondition: The element is added to the top of the stack, and the size is incremented by one.
     *
     * @param element The element to be pushed onto the stack.
     * @return The element that was pushed, or null if the element was null.
     */
    @Override
    public T push(T element) {

        if (element == null) {return  null;}

        Node<T> newNode = new Node<>(element);
        newNode.setNext(top);
        top = newNode;
        size++;
        return element;
    }


    /**
     * Removes and returns the top element of the stack.
     *
     * Precondition: The stack must not be empty.
     * Postcondition: The top element is removed from the stack, and the size is decremented by one.
     *
     * @return The element that was removed, or null if the stack was empty.
     */
    @Override
    public T pop(){
        if(isEmpty()){
            return null;
        }
        T dato = top.getData();
        top = top.getNext();
        size--;
        return dato;
    }


    /**
     * Returns the top element of the stack without removing it.
     *
     * Precondition: None.
     * Postcondition: No change to the stack.
     *
     * @return The element at the top of the stack, or null if the stack is empty.
     */
    @Override
    public T top(){
        if(isEmpty()){
            return null;
        }
        return top.getData();
    }


    /**
     * Checks whether the stack is empty.
     *
     * Precondition: None.
     * Postcondition: No change to the stack.
     *
     * @return true if the stack is empty; false otherwise.
     */
    @Override
    public boolean isEmpty(){
        return top == null;
    }


    /**
     * Returns the number of elements in the stack.
     *
     * Precondition: None.
     * Postcondition: No change to the stack.
     *
     * @return The number of elements currently in the stack.
     */
    public int getSize(){
        return size;
    }

}
