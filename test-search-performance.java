// PART B:

// 3. Create a test program that:
// o Generates a dataset of 100,000 random products (use random product 
// IDs from 1 to 200,000)
// o Measures and compares the execution time of both search methods
// o Tests best, average, and worst cases for each method
// o Outputs results in a formatted table


import java.util.*;

public class TestSearchPerformance {

    public static void main(String[] args) {
        int n = 100000;
        Product[] products = new Product[n];
        Random rand = new Random();

        // 1. Generate dataset
        for (int i = 0; i < n; i++) {
            int id = rand.nextInt(200000) + 1;
            products[i] = new Product(
                    id,
                    "Product" + i,
                    "Category" + (i % 10),
                    rand.nextDouble() * 1000,
                    rand.nextInt(100)
            );
        }

        // 2. Sort array for binary search
        Arrays.sort(products, Comparator.comparingInt(Product::getProductId));

        // Prepare test IDs
        int bestCaseId = products[0].getProductId(); // first element
        int avgCaseId = products[n / 2].getProductId(); // middle element
        int worstCaseId = -1; // not in array

        // 3. Measure Sequential Search
        long seqBest = measureSequential(products, bestCaseId);
        long seqAvg = measureSequential(products, avgCaseId);
        long seqWorst = measureSequential(products, worstCaseId);

        // 4. Measure Binary Search
        long binBest = measureBinary(products, bestCaseId);
        long binAvg = measureBinary(products, avgCaseId);
        long binWorst = measureBinary(products, worstCaseId);

        // 5. Output results
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-20s %-15s %-15s%n", "Case", "Sequential(ns)", "Binary(ns)");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-20s %-15d %-15d%n", "Best Case", seqBest, binBest);
        System.out.printf("%-20s %-15d %-15d%n", "Average Case", seqAvg, binAvg);
        System.out.printf("%-20s %-15d %-15d%n", "Worst Case", seqWorst, binWorst);
        System.out.println("------------------------------------------------------------");
    }

    // Sequential timing
    private static long measureSequential(Product[] products, int targetId) {
        long start = System.nanoTime();
        ProductSearch.sequentialSearchById(products, targetId);
        long end = System.nanoTime();
        return end - start;
    }

    // Binary timing
    private static long measureBinary(Product[] products, int targetId) {
        long start = System.nanoTime();
        ProductSearch.binarySearchById(products, targetId);
        long end = System.nanoTime();
        return end - start;
    }
}