package demo;

public class Product {
    private Integer id;
    private String name;
    private float price;

    //constructor

    public Product(Integer id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    //Phương thức:

    public void getInfo(){
        System.out.println("Mã sản phẩm: "+ id);
        System.out.println(" Tên sản phẩm:  "+ name);
        System.out.printf("Giá sản phẩm : %,.2f VND",price);
        System.out.println();
    }
}


/* Product:
Thuộc tính:
id - String
name - String
price - double
Phương thức:
getInfo() - trả chuỗi thông tin tóm tắt sản phẩm
getters/setters cần thiết
Category:
Thuộc tính:
id - String
name - String
Phương thức:
addProduct(Product p) - thêm product vào category
removeProduct(Product p) - bỏ product khỏi category
getProducts() - trả danh sách sản phẩm thuộc category
getInfo() - trả chuỗi thông tin tóm tắt category (ví dụ bao gồm số lượng sản phẩm)*/