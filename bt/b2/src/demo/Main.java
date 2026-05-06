package demo;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1,"Laptop Dell",360000);
        Product p3 = new Product(2,"Laptop ThinkPad",360000);
        Product p2 = new Product(3,"Laptop ASUS",360000);
        Category c1 = new Category(1,"Laptop");
        p1.getInfo();
        c1.addProduct(p1);
        c1.addProduct(p2);
        c1.addProduct(p3);
        c1.removeProduct(p1);


        System.out.println("Danh sách sản phẩm trong danh mục:");

        for (Product p : c1.getProducts()) {
            p.getInfo();
            System.out.println("----------------");
        }

        c1.getInfo();
    }
}
