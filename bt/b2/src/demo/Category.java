package demo;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Category {
    private Integer id;
    private String name;
    private ArrayList<Product> products;

    public Category(Integer id, String name) {
        this.id = id;
        this.name = name;
        this.products = new ArrayList<>();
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

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<Product> products) {
        this.products = products;
    }

    public void addProduct(Product p){
        products.add(p);
    }

    public void removeProduct (Product p){
        products.remove(p);
        System.out.println("Đã xóa sản phẩm "+ p.getName() + " Khỏi danh mục");
    }

    public void getInfo(){
        System.out.println(" Mã danh mục: "+id
                + " Tên danh mục :  "+ name
                + " Số lượng products:  "+ products.size());

    }


}

/* Category:
Thuộc tính:
id - String
name - String
Phương thức:
addProduct(Product p) - thêm product vào category
removeProduct(Product p) - bỏ product khỏi category
getProducts() - trả danh sách sản phẩm thuộc category
getInfo() - trả chuỗi thông tin tóm tắt category (ví dụ bao gồm số lượng sản phẩm)*/
