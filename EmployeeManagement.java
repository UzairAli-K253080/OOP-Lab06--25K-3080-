package Lab06;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    void work() {
        System.out.println(name + " is working.");
    }
}

// Child Class
class Manager extends Employee {

    Manager(String name) {
        super(name);
    }

    void ManageTeam() {
        System.out.println(name + " is managing the team.");
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Employee E1=new Employee("Ali");
        Manager M1=new Manager("Uzair");
        E1.work();
        M1.work();
        M1.ManageTeam();
    }
}
