package Session09;

public class DigitalProduct extends Product {
    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    public void setSize(double size) { this.size = size; }

    @Override
    public void displayInfo() {
        System.out.printf("[Danh mục: Sản phẩm Số] | ID: %s | Tên: %s | Giá: %.2f | Dung lượng: %.2f MB%n",
                getId(), getName(), getPrice(), size);
    }
}