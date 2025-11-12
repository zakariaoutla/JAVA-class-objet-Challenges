public class Circle {
    int radius;

    public Circle(int radius){
        this.radius = radius;
    }

    public double getArea(){
        return 3.14*(radius*radius);
    }
    public double getCircumference(){
        return 2*3.14*radius;
    }
    public void display(){
        double area = getArea();
        double circl = getCircumference();
        System.out.println("Area: "+area+ " circl: "+circl);
    }

}
