package structures;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom implementation of a hash table using separate chaining to resolve collisions.
 *
 * Precondition: The keys used must properly implement `hashCode()` and `equals()`.
 * Postcondition: Provides basic hash table operations such as put, get, remove, and containsKey.
 *
 * @param <K> Type of the keys.
 * @param <V> Type of the values.
 */
public class OurHashTable<K, V> implements IHashTable<K, V> {
    private HashNode<K, V>[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 36;

    /**
     * Constructs an empty hash table with a default capacity.
     *
     * Precondition: None.
     * Postcondition: The internal array is initialized and ready for use.
     */
    @SuppressWarnings("unchecked")
    public OurHashTable() {
        elements = new HashNode[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * Inserts a new key-value pair into the hash table using separate chaining for collision resolution.
     *
     * Precondition: The key must not already exist in the table. Neither key nor value can be null.
     * Postcondition: The key-value pair is added to the corresponding bucket if the key is not already present.
     *
     * @param key The unique key associated with the value.
     * @param value The value to be stored in the hash table.
     * @throws IllegalArgumentException If the key or value is null.
     */
    @Override
    public void put(K key, V value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and value must not be null.");
        }

        int index = getIndex(key);
        HashNode<K, V> newNode = new HashNode<>(key, value);

        HashNode<K, V> current = elements[index];

        if (current == null) {
            elements[index] = newNode;
            size++;
            return;
        }

        while (current != null) {
            if (current.getKey().equals(key)) {
                return;
            }

            if (current.getNext() == null) {
                current.setNext(newNode);
                size++;
                return;
            }

            current = current.getNext();
        }
    }

    /**
     * Retrieves the value associated with the given key.
     *
     * Precondition: The key must not be null.
     * Postcondition: Returns the corresponding value if found, or null otherwise.
     *
     * @param key The key to search for.
     * @return The value associated with the key, or null if the key is not found.
     * @throws IllegalArgumentException If the key is null.
     */
    @Override
    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null.");
        }

        int index = getIndex(key);
        HashNode<K, V> current = elements[index];

        while (current != null) {
            if (current.getKey().equals(key)) {
                return current.getData();
            }
            current = current.getNext();
        }
        return null;
    }

    /**
     * Removes the key-value pair associated with the given key from the hash table.
     *
     * Precondition: The key must not be null.
     * Postcondition: If the key is found, it is removed and its value is returned.
     *
     * @param key The key to be removed.
     * @return The value previously associated with the key, or null if not found.
     * @throws IllegalArgumentException If the key is null.
     */
    @Override
    public V remove(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null.");
        }

        int index = getIndex(key);
        HashNode<K, V> current = elements[index];
        HashNode<K, V> previous = null;

        while (current != null) {
            if (current.getKey().equals(key)) {
                if (previous == null) {
                    elements[index] = current.getNext();
                } else {
                    previous.setNext(current.getNext());
                }
                size--;
                return current.getData();
            }
            previous = current;
            current = current.getNext();
        }
        return null;
    }

    /**
     * Checks if the hash table contains the given key.
     *
     * Precondition: The key must not be null.
     * Postcondition: Returns true if the key is present, false otherwise.
     *
     * @param key The key to be checked.
     * @return True if the key exists in the table, false otherwise.
     * @throws IllegalArgumentException If the key is null.
     */
    @Override
    public boolean containsKey(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null.");
        }

        return get(key) != null;
    }

    /**
     * Checks whether the hash table is empty.
     *
     * Precondition: None.
     * Postcondition: Returns true if the table contains no elements.
     *
     * @return True if the table is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Calculates the index in the internal array for a given key based on its hash code.
     *
     * Precondition: The key must not be null.
     * Postcondition: Returns a non-negative index within the bounds of the array.
     *
     * @param key The key whose index is to be calculated.
     * @return The computed index for the given key.
     */
    public int getIndex(K key) {
        int hash = key.hashCode();
        int positiveHash = hash & 0x7FFFFFFF;
        return positiveHash % DEFAULT_CAPACITY;
    }

    /**
     * Returns a list containing all the values stored in the hash table.
     *
     * Precondition: None.
     * Postcondition: Returns a list of all values in the table, preserving insertion order within each bucket.
     *
     * @return A list of all values in the hash table.
     */
    public List<V> values() {
        List<V> lista = new ArrayList<>();
        for (HashNode<K, V> node : elements) {
            while (node != null) {
                lista.add(node.getData());
                node = node.getNext();
            }
        }
        return lista;
    }
}
