class Car {
    String model;
    int year;

    // Constructor
    public Car(String model, int year) {
        this.model = model; // 'this' refers to current object
        this.year = year;
    }

    public void displayDetails() {
        System.out.println("Car Model: " + model + ", Year: " + year);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Car c1 = new Car("Honda City", 2020);
        Car c2 = new Car("Toyota Corolla", 2018);

        c1.displayDetails();
        c2.displayDetails();
    }
}
