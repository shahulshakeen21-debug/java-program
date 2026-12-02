class Shape {
}

class Circle extends Shape {
}

class Square extends Shape {
}

class Renderer {

    void draw(Shape s) {
        System.out.println("Drawing Shape");
    }

    void draw(Circle c) {
        System.out.println("Drawing Circle");
    }

    void draw(Square s) {
        System.out.println("Drawing Square");
    }
}

class ShapeRenderer {

    void draw(Shape s) {
        System.out.println("ShapeRenderer: " + s.getClass().getSimpleName());
    }
}

public class OverloadingInheritance {

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape shape1 = new Circle();
        Shape shape2 = new Square();

        System.out.println("Broken overloaded version:");

        r.draw(shape1);
        r.draw(shape2);

        Circle c = new Circle();
        Square s = new Square();

        r.draw(c);
        r.draw(s);

        System.out.println("\nFixed overriding version:");

        ShapeRenderer sr = new ShapeRenderer();

        sr.draw(new Circle());
        sr.draw(new Square());
    }
}