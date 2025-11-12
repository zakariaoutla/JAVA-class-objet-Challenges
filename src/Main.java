//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Student
     Student student1 = new Student("Zakaria", 26, 100);
     student1.displayInfo();
     ////////////////
       //Product
     Product p1 = new Product(102, "RTX3090", 3000);
     p1.displayProduct();
     ///////////////
        //Rectangle Area
        Rectangle reg1 = new Rectangle(23, 34);
               reg1.display();
     ///////////////
        BankAccount bank1 = new BankAccount(1987465373, 5000);
        bank1.deposit(200);
        bank1.withdraw(200);
        bank1.displayBalance();
     ///////////////
       //Car
        Car car = new Car("Mercedes-Benz ", "Benz ", 1996);
        car.displayCar();
     ///////////////
     //Circl
     Circle circle = new Circle(2);
     circle.display();
     /// //////////////
     //Movie
       Movie movie = new Movie("Game of throne", 7);
       movie.displayRating();
     //////////////////
     //Employee
          Employee emp1 = new Employee("Zakaria", 10000);
          emp1.display();
     /////////////////
     //Book
        Book book1 = new Book("The Great Gatsby", "Zakaria" , 150);
        Book book2 = new Book("To Kill a Mockingbird", "Zakaria" , 150);
        Book book3 = new Book("A Novel", "Zakaria" , 150);
        book1.display();
        book2.display();
        book3.display();
     ///////////////////
     //Temperature
     Temperature tempe1 = new Temperature(30);
     tempe1.display();

    }
}