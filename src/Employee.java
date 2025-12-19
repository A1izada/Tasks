public class Employee extends Person {
    int salary;

    public Employee(String name, int age, int salary) {
        super(name, age);
        this.salary = salary;
    }
}
