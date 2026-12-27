import model.Team;
import structures.HashNode;
import structures.OurHashTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class HashTableTest {

    private OurHashTable<String, Integer> table;

    public void setUpEmptyTable() {
        table = new OurHashTable<>();
    }

    public void setUpTableWithElements() {
        table = new OurHashTable<>();
        table.put("a", 10);
        table.put("b", 20);
        table.put("c", 30);
    }

    @Test
    public void testSameIndex() {
        setUpEmptyTable();
        int index1 = table.getIndex("Aa");
        int index2 = table.getIndex("BB");
        int index3 = table.getIndex("aAaA");

        assertEquals(index1, index2);
        assertEquals(index2, index3);

    }


    //Test put
    @Test
    public void testPutInEmptyTable() {
        setUpEmptyTable();
        table.put("x", 100);
        assertEquals(100, table.get("x"));
    }

    @Test
    public void testPutWithExistingKeyNoOverwrite() {
        setUpTableWithElements();
        table.put("a", 999);
        assertEquals(10, table.get("a"));

    }


    @Test
    public void testPutCollisionHandling() {
        setUpEmptyTable();
        table.put("Aa", 1);
        table.put("BB", 2);
        assertEquals(1, table.get("Aa"));
        assertEquals(2, table.get("BB"));

    }


    //Test get
    @Test
    public void testGetExistingKey() {
        setUpTableWithElements();
        assertEquals(20, table.get("b"));
    }

    @Test
    public void testGetNonExistingKey() {
        setUpEmptyTable();
        assertNull(table.get("Jhoan"));
    }

    @Test
    public void testGetFromCollisionList() {
        setUpEmptyTable();
        table.put("Aa", 1);
        table.put("BB", 2);
        assertEquals(2, table.get("BB"));
    }


    //Test remove
    @Test
    public void testRemoveExistingKey() {
        setUpTableWithElements();
        Integer removed = table.remove("b");
        assertEquals(20, removed);
        assertNull(table.get("b"));
    }

    @Test
    public void testRemoveNonExistingKey() {
        setUpEmptyTable();
        assertNull(table.remove("Juan"));
    }

    @Test
    public void testRemoveMiddleOfCollisionList() {
        setUpEmptyTable();
        table.put("Aa", 1);
        table.put("BB", 2);
        table.put("aAaA", 3);

        table.remove("BB");
        assertNull(table.get("BB"));
        assertEquals(1, table.get("Aa"));
        assertEquals(3, table.get("aAaA"));
    }


    //Test contains
    @Test
    public void testContainsKeyTrue() {
        setUpTableWithElements();
        assertTrue(table.containsKey("c"));
    }

    @Test
    public void testContainsKeyFalse() {
        setUpEmptyTable();
        assertFalse(table.containsKey("F"));
    }

    @Test
    public void testContainsKeyInCollision() {
        setUpEmptyTable();
        table.put("Aa", 1);
        table.put("BB", 2);
        assertTrue(table.containsKey("BB"));
    }


    //Test isEmpty
    @Test
    public void testIsEmptyInitially() {
        setUpEmptyTable();
        assertTrue(table.isEmpty());
    }

    @Test
    public void testIsEmptyAfterInsertions() {
        setUpTableWithElements();
        assertFalse(table.isEmpty());
    }

    @Test
    public void testIsEmptyAfterInsertAndRemoveAll() {
        setUpTableWithElements();
        table.remove("a");
        table.remove("b");
        table.remove("c");
        assertTrue(table.isEmpty());
    }

}