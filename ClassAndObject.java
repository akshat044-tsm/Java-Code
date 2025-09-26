class Car {
    // Fields (state)
    String brand;
    String color;
    int speed;

    // Constructor
    public Car(String brand, String color) {
        this.brand = brand;
        this.color = color;
        this.speed = 0;
    }

    // Method (behavior)
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(brand + " accelerated to " + speed + " km/h");
    }

    public void brake(int decrement) {
        speed -= decrement;
        if(speed < 0) speed = 0;
        System.out.println(brand + " slowed down to " + speed + " km/h");
    }
}


public class ClassAndObject {
    public static void main(String[] args) {
        Car car1 = new Car("BMW", "Black");
        Car car2 = new Car("Audi", "White");

        car1.accelerate(50);
        car2.brake(10);
    }
}
