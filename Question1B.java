class Vehicle {
    private String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void move() {
        System.out.println(brand + " sedang bergerak.");
    }

    public String getBrand() { return brand; }
}

class Car extends Vehicle {
    public Car(String brand) { super(brand); }
    
    @Override
    public void move() {
        System.out.println("Mobil " + getBrand() + " melaju di jalan tol.");
    }
}

class Motorbike extends Vehicle {
    public Motorbike(String brand) { super(brand); }

    @Override
    public void move() {
        System.out.println("Motor " + getBrand() + " selap-selip di kemacetan.");
    }
}

public class Question1B {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota");
        Motorbike myMoto = new Motorbike("Yamaha");

        myCar.move();
        myMoto.move();
    }
}