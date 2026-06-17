package com.example;

public class HashExplorer {
    
    /**
     * Simple division method hash function
     */
    public static int simpleHash(String key, int tableSize) {
        // Convert string to integer and apply modulo
        // Hint: Use key.hashCode() to get integer representation

        int hash = key.hashCode();

        return Math.abs(hash) % tableSize;
    }
    
    /**
     * Improved hash using MAD method
     */
    public static int madHash(String key, int tableSize) {
        int a = 7;  // multiplier
        int b = 3;  // additive constant
        int p = 101; // prime number > tableSize
        
        // Apply MAD formula: ((a*hashCode + b) % p) % tableSize

        int hash = key.hashCode();

        return Math.abs((a * hash + b) % p) % tableSize;
    }
    
    /**
     * Test hash functions with sample data
     */
    public static void main(String[] args) {
        String[] testKeys = {"alice", "bob", "charlie", "david", "emma", 
                           "frank", "grace", "henry", "iris", "jack"};
        int tableSize = 7;
        
        System.out.println("Key\t\tSimple Hash\tMAD Hash");
        System.out.println("---\t\t-----------\t--------");
        
        for (String key : testKeys) {
            int simple = simpleHash(key, tableSize);
            int mad = madHash(key, tableSize);
            System.out.printf("%-10s\t%d\t\t%d%n", key, simple, mad);
        }
        
        // Count collisions for each method
        countCollisions(testKeys, tableSize);
    }
    
    /**
     * Count and display collision statistics
     */
    public static void countCollisions(String[] keys, int tableSize) {
        // Create arrays to track which buckets are used
        int[] simpleBuckets = new int[tableSize];
        int[] madBuckets = new int[tableSize];

        // Count how many keys map to each bucket
        for (String key : keys) {

            int simpleIndex = simpleHash(key, tableSize);
            simpleBuckets[simpleIndex]++;

            int madIndex = madHash(key, tableSize);
            madBuckets[madIndex]++;
        }

        int simpleCollisions = 0;
        int madCollisions = 0;

        for (int i = 0; i < tableSize; i++) {

            if (simpleBuckets[i] > 1) {
                simpleCollisions += simpleBuckets[i] - 1;
            }

            if (madBuckets[i] > 1) {
                madCollisions += madBuckets[i] - 1;
            }
        }

        // Display results
        System.out.println("\nSimple Hash Bucket Usage:");
        for (int i = 0; i < tableSize; i++) {
            System.out.println("Bucket " + i + ": " + simpleBuckets[i] + " keys");
        }
        System.out.println("Simple Hash Collisions: " + simpleCollisions);

        System.out.println("\nMAD Hash Bucket Usage:");
        for (int i = 0; i < tableSize; i++) {
            System.out.println("Bucket " + i + ": " + madBuckets[i] + " keys");
        }
        System.out.println("MAD Hash Collisions: " + madCollisions);
    }
}