import java.util.*;

public class TechMartSearchTest {


    public static Product sequentialSearchById(Product[] products, int targetId) {
        for (Product p : products) {
            if (p.productId == targetId) {
                return p;
            }
        }
        return null;
    }

    public static Product binarySearchById(Product[] products, int targetId) {
        int left = 0, right = products.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (products[mid].productId == targetId)
                return products[mid];
            else if (products[mid].productId < targetId)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return null;
    }

    public static Product searchByName(Product[] products, String targetName) {
        for (Product p : products) {
            if (p.productName.equalsIgnoreCase(targetName)) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        int n = 100000;
        Product[] products = new Product[n];
        Random rand = new Random();

        // Generate random products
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

        // Sort for binary search
        Arrays.sort(products, Comparator.comparingInt(p -> p.productId));

        int bestCaseId = products[0].productId;
        int avgCaseId = products[n / 2].productId;
        int worstCaseId = -1;

        System.out.println("Search Performance (in nanoseconds)");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-20s %-15s %-15s%n", "Case", "Sequential", "Binary");
        System.out.println("-------------------------------------------------------------");

        testCase("Best Case", products, bestCaseId);
        testCase("Average Case", products, avgCaseId);
        testCase("Worst Case", products, worstCaseId);
    }

    public static void testCase(String label, Product[] products, int targetId) {
        long startSeq = System.nanoTime();
        sequentialSearchById(products, targetId);
        long endSeq = System.nanoTime();

        long startBin = System.nanoTime();
        binarySearchById(products, targetId);
        long endBin = System.nanoTime();

        System.out.printf("%-20s %-15d %-15d%n",
                label,
                (endSeq - startSeq),
                (endBin - startBin));
    }
}