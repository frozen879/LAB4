package com.example;

public class HashMapLinearProbing implements Map {
    private MapNode[] table;
    private int size;
    private int capacity;
    private final MapNode DELETED = new MapNode("DELETED", null); // Tombstone

    public HashMapLinearProbing(int initialCapacity) {
        this.capacity = initialCapacity;
        this.table = new MapNode[capacity];
        this.size = 0;
    }

    private int hash(String key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    @Override
    public Object put(String key, Object data) {
        if (size >= capacity * 0.75) { // Check load factor
            System.out.println("Warning: High load factor!");
        }

        int index = hash(key);
        int originalIndex = index;

        // Implement linear probing:
        // 1. Start at hash(key)
        // 2. If empty or DELETED, insert here
        // 3. If same key, update value
        // 4. Otherwise, move to next index (circular)
        // 5. Handle full table case

        int tries = 0;
        while (tries < capacity) {
            if (table[index] == null || table[index] == DELETED) {
                table[index] = new MapNode(key, data);
                size++;
                return null;
            }
            if (table[index].getKey().equals(key)) {
                Object old = table[index].getData();
                table[index].setData(data);
                return old;
            }
            index++;
            if (index == capacity) {
                index = 0;
            }
            tries++;
        }
        System.out.println("Table is full!");
        return null; // Placeholder
    }

    @Override
    public Object get(String key) {
        // Similar probing logic for retrieval

        int index = hash(key);
        int tries = 0;
        while (tries < capacity) {
            if (table[index] == null) {
                return null;
            }
            if (table[index] != DELETED && table[index].getKey().equals(key)) {
                return table[index].getData();
            }
            index++;
            if (index == capacity) {
                index = 0;
            }
            tries++;
        }
        return null; // Placeholder
    }

    @Override
    public Object remove(String key) {
        // Find key and mark as DELETED (tombstone)

        int index = hash(key);
        int tries = 0;
        while (tries < capacity) {
            if (table[index] == null) {
                return null;
            }
            if (table[index] != DELETED && table[index].getKey().equals(key)) {
                Object old = table[index].getData();
                table[index] = DELETED;
                size--;
                return old;
            }
            index++;
            if (index == capacity) {
                index = 0;
            }
            tries++;
        }
        return null; // Placeholder
    }

    // Implement remaining methods...
    @Override
    public boolean containsKey(String key) { return get(key) != null; }

    @Override
    public int size() { return size; }

    @Override
    public void print() {
        /* Implementation similar to chaining version */
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null) {
                System.out.print(i + " : ");
                System.out.print(table[i].getKey() + " -> ");
                System.out.println(table[i].getData());
            } else {
                if (i % 3 == 0) {
                    System.out.println(i + " : empty");
                }
            }
        }
    }
}