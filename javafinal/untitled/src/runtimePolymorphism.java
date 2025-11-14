class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {
    @Override
    void work() {
        System.out.println("Developer is writing code");
    }
}

class Manager extends Employee {
    @Override
    void work() {
        System.out.println("Manager is planning tasks");
    }
}

public class runtimePolymorphism {
    public static void main(String[] args) {
        Employee emp;

        emp = new Developer();
        emp.work();

        emp = new Manager();
        emp.work();
    }
}

