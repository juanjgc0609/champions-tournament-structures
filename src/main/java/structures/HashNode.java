package structures;

public class HashNode<K,V> {
    private K key;
    private V data;
    private HashNode<K,V> next;

    public HashNode(K key, V data) {
        this.key = key;
        this.data = data;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) { this.key = key; }

    public V getData() {
        return data;
    }

    public void setData(V data) {
        this.data = data;
    }

    public HashNode<K,V> getNext() {
        return next;
    }

    public void setNext(HashNode<K,V> next) {
        this.next = next;
    }

}