import  java.util.ArrayList;
import  java.util.Scanner;

class Product{
    String name;
    double price;

    Product(String name, double price){
        this.name = name;
        this.price = price;
    }
}

public class Act6 {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 25000.0));
        products.add(new Product("Smartphone", 14999.99));
        products.add(new Product("Smartwatch", 19999.99));
        products.add(new Product("Charger", 250.0));
        products.add(new Product("Earphone", 100.0));

        System.out.print("Enter minimum price:");
        double minPrice = scanner.nextDouble();

        long count = products.stream().filter(p -> p.price > minPrice).count();

        System.out.println("Products with the minimum price of " + minPrice + " : " + count);

    }
}
