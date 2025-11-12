public class Student {
    String name;
    int age;
    int grade;

    public Student(String name, int age, int grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public void displayInfo(){
        System.out.println("-Name: " +name+ "- Age: "+ age + " -grade: "+grade );
    }
}

