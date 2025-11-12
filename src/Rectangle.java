public class Rectangle {
    double length;
    double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }
    public double calculateArea(){
          return length * width;
    }

    public void display(){
        double resulte = calculateArea();
        System.out.println("Rectangle Area: "+length+ "x"+width +"="+ resulte+"m");
    }
}
