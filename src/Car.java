public class Car {
    String brand;
    String model;
    int year;

    public Car(String brand, String model, int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public Car(){}

    public void displayCar(){
        System.out.println("Brand: "+brand+ "Model: "+ model+ "Year: "+ year);
    }
}
