abstract class Employee {
    String name;
    abstract double calculateSalary(); 
    
    void displayInfo() { 
         System.out.println("Nama: " + name); 
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary = 8000000;

    public FullTimeEmployee(String name) {
         this.name = name; 
    }

    @Override
    double calculateSalary() {
        return monthlySalary; 
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate = 50000;

    public PartTimeEmployee(String name, int hours) { 
        this.name = name; 
        this.hoursWorked = hours;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate; 
    }
}

public class Question3B {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Ikhsan");
        Employee emp2 = new PartTimeEmployee("Budi", 20);

        emp1.displayInfo();
        System.out.println("Gaji: " + emp1.calculateSalary());

        emp2.displayInfo();
        System.out.println("Gaji: " + emp2.calculateSalary());
    }
}