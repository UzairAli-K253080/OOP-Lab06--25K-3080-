package Lab06;
class Employee1 {
    String name;
    double salary;
    Employee1(String name){
        this.name=name;
    }
    public void displaySalary(){
        System.out.println("Salary is " + salary);
    }

}
class PermenantEmployee extends Employee1 {

    PermenantEmployee(String name) {
        super(name);
    }

    public void calculatebonus(){
         int bonus=(int) (salary*0.1);
        System.out.println("Bonuis is " + bonus);
        }
}
public class Company {
    static void main(String[] args) {
        PermenantEmployee PE1 =new PermenantEmployee("Uzair Ali");
        PE1.salary=5000.0;
        PE1.displaySalary();
        PE1.calculatebonus();

    }


}
