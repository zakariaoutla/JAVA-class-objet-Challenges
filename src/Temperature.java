public class Temperature {
    double celsius;

    public Temperature(double celsius){
        this.celsius = celsius;
    }

    public double toFahrenheit(){
        return  (celsius * 9/5) + 32;
    }

    public void display(){
        double cel = toFahrenheit();
        System.out.println("-Celsius: "+celsius+ " -Temperature: "+cel);
    }
}
