import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog();
        Animal animal2 = new Cat();

        animal.sound();
        animal2.sound();


        Employee employee = new Employee("Vugar", 21, 1000);
        System.out.println(employee.getName());
        System.out.println(employee.getAge());
        System.out.println(employee.salary);


        Shape s1 = new Circle(5);
        Shape s2 = new Square(5);

        System.out.println(s1.area());
        System.out.println(s2.area());


        ElectricCar tesla = new ElectricCar();

        tesla.start();
        tesla.speedUp();
        tesla.chargeBattery();

        Employee2 ep = new Manager();
        Employee2 ep2 = new Developer();

        System.out.println(ep.calculateSalary());
        System.out.println(ep2.calculateSalary());


    }
}