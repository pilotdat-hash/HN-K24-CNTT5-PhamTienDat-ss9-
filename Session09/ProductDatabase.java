package Session09;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    public void addProduct(Product product) { products.add(product); }
    public List<Product> getAllProducts() { return products; }
    public boolean removeProduct(String id) { return products.removeIf(p -> p.getId().equals(id)); }
    public Optional<Product> findById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}
