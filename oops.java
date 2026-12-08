class Shape {
    public void area() {
        System.out.println("Area of the shape");
    }
}

class Triangle extends Shape {
    public void area(int l, int h) {
        System.out.println(1 / 2 * l * h);
    }
}

// class EquilalateralTriangle extends Triangle {
// public void area(int l, int h) {
// System.out.println(1 / 2 * l * h);
// }
// }

class Circle extends Shape {
    public void area(int r) {
        System.out.println(3.14 * r * r);
    }
}

public class oops {
    public static void main(String args[]) {
    }
}