public class Product {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void displayProduct(){
        System.out.println("Product Id: "+id+ " Product title: " + name+ " Price: " + price+"$");
    }
}
