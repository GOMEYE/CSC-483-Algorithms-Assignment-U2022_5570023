// Question 1

// Part C: Hybrid Search Approach

import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

Product[] products;                  // Sorted by ID
Map<String, List<Product>> nameIndex; // Name → Products

public class Product {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name.toLowerCase();
        this.price = price;
    }
}


public class HybridSearch {

    private Product[] products;
    private Map<String, List<Product>> nameIndex;

    public HybridSearch(Product[] products) {
        this.products = products;
        Arrays.sort(this.products, Comparator.comparingInt(p -> p.id));
        buildNameIndex();
    }

    // Build name index
    private void buildNameIndex() {
        nameIndex = new HashMap<>();
        for (Product p : products) {
            nameIndex.computeIfAbsent(p.name, k -> new ArrayList<>()).add(p);
        }
    }

    // Binary Search by ID
    public Product searchById(int id) {
        int left = 0, right = products.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (products[mid].id == id)
                return products[mid];
            else if (products[mid].id < id)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return null;
    }

    // Fast name search using index
    public List<Product> searchByName(String name) {
        return nameIndex.getOrDefault(name.toLowerCase(), new ArrayList<>());
    }

    // Add product while maintaining sorted order
    public void addProduct(Product newProduct) {
        Product[] newArray = new Product[products.length + 1];

        int i = 0, j = 0;

        // Insert in sorted order
        while (i < products.length && products[i].id < newProduct.id) {
            newArray[j++] = products[i++];
        }

        newArray[j++] = newProduct;

        while (i < products.length) {
            newArray[j++] = products[i++];
        }

        products = newArray;

        // Update name index
        nameIndex.computeIfAbsent(newProduct.name, k -> new ArrayList<>())
                 .add(newProduct);
    }
}


// JUnit Tests
public class HybridSearchTest {

    @Test
    void testSearchById() {
        Product[] products = {
            new Product(1, "Laptop", 1000),
            new Product(2, "Phone", 500),
            new Product(3, "Tablet", 300)
        };

        HybridSearch hs = new HybridSearch(products);

        assertEquals("phone", hs.searchById(2).name);
        assertNull(hs.searchById(99));
    }

    @Test
    void testSearchByName() {
        Product[] products = {
            new Product(1, "Laptop", 1000),
            new Product(2, "Laptop", 1200)
        };

        HybridSearch hs = new HybridSearch(products);

        List<Product> result = hs.searchByName("Laptop");
        assertEquals(2, result.size());
    }

    @Test
    void testAddProduct() {
        Product[] products = {
            new Product(1, "Laptop", 1000),
            new Product(3, "Tablet", 300)
        };

        HybridSearch hs = new HybridSearch(products);
        hs.addProduct(new Product(2, "Phone", 500));

        assertEquals(2, hs.searchById(2).id);
        assertEquals(1, hs.searchByName("Phone").size());
    }
}


