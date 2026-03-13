package Lab06;
class Person{
    String name;
    Person(String name){
        this.name = name;
    }
    public void DisplayPerson(){
        System.out.println("Person name is " + name);
    }
}
class Student extends Person{

    Student(String name) {
        super(name);
    }
    public void displayStudent(){
        System.out.println("Student name is "+ name);}
}
class GraduateStudent extends Student{
    GraduateStudent(String name) {
        super(name);
    }
    public void Research(){
        System.out.println(name+" is on research");}
}
public class University {
    public static void main(String[] args) {
        GraduateStudent gs = new GraduateStudent("Ali");
        gs.DisplayPerson();
        gs.displayStudent();
        gs.Research();
    }
}
