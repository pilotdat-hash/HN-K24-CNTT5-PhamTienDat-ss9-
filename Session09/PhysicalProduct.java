package Session09;

public class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public void displayInfo() {
        System.out.printf("[Danh mục: Sản phẩm Vật lý] | ID: %s | Tên: %s | Giá: %.2f | Trọng lượng: %.2f kg%n",
                getId(), getName(), getPrice(), weight);
    }
}

