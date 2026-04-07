// PART B:

// 2. Implement the following search methods:
// o sequentialSearchById(Product[] products, int targetId) - returns the 
// product or null
// o binarySearchById(Product[] products, int targetId) - assumes array is 
// sorted by ID
// o searchByName(Product[] products, String targetName) - sequential 
// search since names are unsorted

class SearchAlgorithms {

    // Sequential Search by ID
    public static Product sequentialSearchById(Product[] products, int targetId) {
        for (Product p : products) {
            if (p.productId == targetId) {
                return p;
            }
        }
        return null;
    }

    // Binary Search by ID (array must be sorted)
    public static Product binarySearchById(Product[] products, int targetId) {
        int left = 0;
        int right = products.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (products[mid].productId == targetId) {
                return products[mid];
            } else if (products[mid].productId < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    // Sequential Search by Name
    public static Product searchByName(Product[] products, String targetName) {
        for (Product p : products) {
            if (p.productName.equalsIgnoreCase(targetName)) {
                return p;
            }
        }
        return null;
    }
}