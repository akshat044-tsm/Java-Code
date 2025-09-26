abstract class Shape {
    abstract void draw(); // no body
}

class Circle extends Shape {
    void draw() { System.out.println("Drawing Circle"); }
}

 class AbstractionDemo {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.draw();
    }
}


interface Drawable {
    void draw();
}

class Rectangle implements Drawable {
    public void draw() { System.out.println("Drawing Rectangle"); }
}

 class InterfaceDemo {
    public static void main(String[] args) {
        Drawable d = new Rectangle();
        d.draw();
    }
}


public class Abstraction {
    public static void main(String[] args) {
    AbstractionDemo.main(null);
    InterfaceDemo.main(null);
    }
}
