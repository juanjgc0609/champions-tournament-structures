package structures;

/**
 * A generic hash table interface defining basic operations.
 *
 * @param <K> The type of keys maintained by the hash table.
 * @param <V> The type of mapped values.
 */
public interface IHashTable<K, V> {

    /**
     * Inserts a key-value pair into the hash table.
     *
     * Precondition: The key must not already exist in the table. Neither key nor value can be null.
     * Postcondition: The key-value pair is added to the table.
     *
     * @param key The unique key associated with the value.
     * @param value The value to be stored in the hash table.
     * @throws IllegalArgumentException If the key or value is null.
     */
    void put(K key, V value);

    /**
     * Retrieves the value associated with the specified key.
     *
     * Precondition: The key must not be null.
     * Postcondition: No change to the hash table.
     *
     * @param key The key whose associated value is to be returned.
     * @return The value associated with the key, or null if the key is not found.
     */
    V get(K key);

    /**
     * Removes the key-value pair associated with the specified key from the hash table.
     *
     * Precondition: The key must not be null.
     * Postcondition: The key-value pair is removed from the hash table if it exists.
     *
     * @param key The key whose mapping is to be removed.
     * @return The value previously associated with the key, or null if the key was not found.
     */
    V remove(K key);

    /**
     * Checks if the hash table contains the specified key.
     *
     * Precondition: The key must not be null.
     * Postcondition: No change to the hash table.
     *
     * @param key The key to be checked.
     * @return true if the key exists in the table; false otherwise.
     */
    boolean containsKey(K key);

    /**
     * Checks if the hash table is empty.
     *
     * Precondition: None.
     * Postcondition: No change to the hash table.
     *
     * @return true if the table contains no key-value mappings; false otherwise.
     */
    boolean isEmpty();
}
