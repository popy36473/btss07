package demo;

public class Main {
    public static void main(String[] args) {
        Book book = new Book();

        book.title = "Doraemon";
        book.author = "Fujiko F. Fujio";
        book.price = 50.00;

        book.printInfo();
    }
}
