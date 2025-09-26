 
class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ")";
    }
}

 
class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public void bark() {
        System.out.println(getName() + " is barking.");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating dog food.");
    }

    @Override
    public String toString() {
        return getName() + " (Dog, Age: " + getAge() + ", Breed: " + breed + ")";
    }
}

 
class Cat extends Animal {
    private String color;

    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public void meow() {
        System.out.println(getName() + " is meowing.");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating cat food.");
    }

    @Override
    public String toString() {
        return getName() + " (Cat, Age: " + getAge() + ", Color: " + color + ")";
    }
}

 
public class Inheritance {
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("Buddy", 3, "Golden Retriever"),
            new Cat("Whiskers", 2, "White")
        };

        for (Animal animal : animals) {
            System.out.println(animal);
            animal.eat();

             
        }
    }
}

