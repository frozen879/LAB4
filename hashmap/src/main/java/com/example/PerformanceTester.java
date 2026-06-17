package com.example;
import java.util.Random;

public class PerformanceTester {
    
    /**
     * Generate test data
     */
    public static String[] generateTestData(int count) {
        String[] data = new String[count];
        Random random = new Random(42); // Fixed seed for reproducibility
        
        for (int i = 0; i < count; i++) {
            // Generate random strings of length 5-10
            int length = 5 + random.nextInt(6);
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < length; j++) {
                sb.append((char)('a' + random.nextInt(26)));
            }
            data[i] = sb.toString();
        }
        return data;
    }
    
    /**
     * Test insertion performance
     */
    public static long testInsertions(Map map, String[] keys, String[] values) {
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i], values[i]);
        }
        
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }
    
    /**
     * Test retrieval performance
     */
    public static long testRetrievals(Map map, String[] keys) {
        long startTime = System.currentTimeMillis();
        
        for (String key : keys) {
            map.get(key);
        }
        
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }
    
    /**
     * Test performance with different load factors
     */
    public static void testLoadFactors() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Load Factor Impact Analysis");
        System.out.println("=" .repeat(50));

        String[] keys = generateTestData(1000);
        String[] values = new String[1000];
        for (int i = 0; i < 1000; i++) {
            values[i] = "Value_" + i;
        }
        
        // Test different table sizes (affecting load factor)
        int[] tableSizes = {500, 750, 1000, 1500, 2000}; // Load factors: 2.0, 1.33, 1.0, 0.67, 0.5
        
        for (int tableSize : tableSizes) {
            HashMapChaining map = new HashMapChaining(tableSize);
            
            // Insert all data
            long insertTime = testInsertions(map, keys, values);
            long retrievalTime = testRetrievals(map, keys);
            
            double loadFactor = (double)keys.length / tableSize;
            
            System.out.printf("Table Size: %d, Load Factor: %.2f%n", tableSize, loadFactor);
            System.out.printf("Insert Time: %dms, Retrieval Time: %dms%n", insertTime, retrievalTime);
            map.printCollisionStats();
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Test with different data sizes
        int[] testSizes = {100, 500, 1000, 2000};
        
        System.out.println("Performance Comparison: LinkedListMap vs HashMapChaining");
        System.out.println("=" .repeat(60));

        for (int size : testSizes) {
            System.out.println("\nTesting with " + size + " entries:");
            
            // Generate test data
            String[] keys = generateTestData(size);
            String[] values = new String[size];
            for (int i = 0; i < size; i++) {
                values[i] = "Value_" + i;
            }
            
            // Test LinkedListMap (provided in lesson materials)
            // LinkedListMap llMap = new LinkedListMap();
            // long llInsertTime = testInsertions(llMap, keys, values);
            // long llRetrievalTime = testRetrievals(llMap, keys);
            
            // Test HashMapChaining
            HashMapChaining hmMap = new HashMapChaining(size / 2); // Load factor ≈ 2.0
            long hmInsertTime = testInsertions(hmMap, keys, values);
            long hmRetrievalTime = testRetrievals(hmMap, keys);
            
            // Display results
            System.out.println("HashMap Insert Time: " + hmInsertTime + "ms");
            System.out.println("HashMap Retrieval Time: " + hmRetrievalTime + "ms");
            
            // Show collision statistics
            hmMap.printCollisionStats();
        }
    }
}