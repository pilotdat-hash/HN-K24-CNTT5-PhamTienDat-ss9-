package Session09;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ProductDatabase db = ProductDatabase.getInstance();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n---------------------- QUAN LY SAN PHAM ----------------------");
            System.out.println("1. Them moi san pham");
            System.out.println("2. Xem danh sach san pham");
            System.out.println("3. Cap nhat thong tin san pham");
            System.out.println("4. Xoa san pham");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                if (choice == 5) break;
                handleChoice(choice);
            } catch (Exception e) {
                System.out.println("Loi: Vui long nhap so hop le!");
            }
        }
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.println("--- THEM MOI SAN PHAM ---");
                System.out.println("Chon danh muc san pham:");
                System.out.println("  1. San pham Vat ly (Physical)");
                System.out.println("  2. San pham Ky thuat so (Digital)");
                System.out.print("Lua chon cua ban (1 hoac 2): ");

                int type = Integer.parseInt(sc.nextLine());

                if (type != 1 && type != 2) {
                    System.out.println("Loai san pham khong ton tai!");
                    break;
                }

                System.out.print("Nhap ID: "); String id = sc.nextLine();
                System.out.print("Nhap Ten: "); String name = sc.nextLine();
                System.out.print("Nhap Gia: "); double price = Double.parseDouble(sc.nextLine());

                if (type == 1) {
                    System.out.print("Nhap Trong luong: ");
                    double weight = Double.parseDouble(sc.nextLine());
                    db.addProduct(ProductFactory.createProduct(1, id, name, price, weight));
                    System.out.println("Da them San pham Vat ly thanh cong.");
                } else {
                    System.out.print("Nhap Dung luong: ");
                    double size = Double.parseDouble(sc.nextLine());
                    db.addProduct(ProductFactory.createProduct(2, id, name, price, size));
                    System.out.println("Da them San pham Ky thuat so thanh cong.");
                }
                break;

            case 2:
                System.out.println("\n--- DANH SACH SAN PHAM ---");
                if (db.getAllProducts().isEmpty()) {
                    System.out.println("Danh sach trong.");
                } else {
                    db.getAllProducts().forEach(Product::displayInfo);
                }
                break;

            case 3:
                System.out.print("Nhap ID can sua: ");
                String updateId = sc.nextLine();
                db.findById(updateId).ifPresentOrElse(p -> {
                    System.out.print("Ten moi: "); p.setName(sc.nextLine());
                    System.out.print("Gia moi: "); p.setPrice(Double.parseDouble(sc.nextLine()));
                    if (p instanceof PhysicalProduct) {
                        System.out.print("Trong luong moi: ");
                        ((PhysicalProduct) p).setWeight(Double.parseDouble(sc.nextLine()));
                    } else if (p instanceof DigitalProduct) {
                        System.out.print("Dung luong moi: ");
                        ((DigitalProduct) p).setSize(Double.parseDouble(sc.nextLine()));
                    }
                    System.out.println("Cap nhat thanh cong");
                }, () -> System.out.println("Khong tim thay ID"));
                break;

            case 4:
                System.out.print("Nhap ID can xoa: ");
                if (db.removeProduct(sc.nextLine())) {
                    System.out.println("Xoa thanh cong");
                } else {
                    System.out.println("Khong tim thay ID");
                }
                break;
        }
    }
}