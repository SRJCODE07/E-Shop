public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(001, "Laptop", 18000);
        Product p2 = new Product(002, "Mouse", 800);
        Product p3 = new Product(003, "keyboard", 1500);

        System.out.println("==== E-SHOP PRODUCT CATALOG ===");
        System.out.println("Product ID: " + p1.getProductId());
        System.out.println("Product Name: " + p1.getProductName());
        System.out.println("Price: " + p1.getPrice());

        System.out.println("-------------------------------------------------------");
        System.out.println("Product ID: " + p2.getProductId());
        System.out.println("Product Name: " + p2.getProductName());
        System.out.println("Price: " + p2.getPrice());
        System.out.println("-------------------------------------------------------");
        System.out.println("Product ID: " + p3.getProductId());
        System.out.println("Product Name: " + p3.getProductName());
        System.out.println("Price: " + p3.getPrice());

    }
    
}
