package triangle;

public class Triangle {
    private final double x1;
    private final double y1;
    private final double x2;
    private final double y2;
    private final double x3;
    private final double y3;

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        if (!Double.isFinite(x1) || !Double.isFinite(y1) || !Double.isFinite(x2)
                || !Double.isFinite(y2) || !Double.isFinite(x3) || !Double.isFinite(y3)) {
            throw new IllegalArgumentException("Координаты должны быть конечными числами");
        }
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;

        double determinant = (x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1);
        if (getA() == 0 || getB() == 0 || getC() == 0 || determinant == 0) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }
    }
// длины отрезков
    public double getA() {
        return Math.hypot(x2 - x1, y2 - y1);
    }

    public double getB() {
        return Math.hypot(x3 - x2, y3 - y2);
    }

    public double getC() {
        return Math.hypot(x1 - x3, y1 - y3);
    }

    public double getPerimeter() {
        return getA() + getB() + getC();
    }


    public double getArea() {
        return Math.abs((x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1)) / 2;
    }

    @Override
    public String toString() {
        return "Triangle{(" + x1 + ", " + y1 + "), (" + x2 + ", " + y2
                + "), (" + x3 + ", " + y3 + ")}";
    }

    public static void main(String[] args) {
        Triangle first = new Triangle(0, 0, 3, 0, 0, 4);
        Triangle second = new Triangle(0, 0, 2, 0, 1, 2);
        Triangle[] triangles = {first, second};

        for (Triangle triangle : triangles) {
            System.out.println(triangle);
            System.out.printf("Стороны: %.2f, %.2f, %.2f%n", triangle.getA(), triangle.getB(), triangle.getC());
            System.out.printf("Периметр: %.2f%nПлощадь: %.2f%n%n",
                    triangle.getPerimeter(), triangle.getArea());
        }

        try {
            new Triangle(0, 0, 1, 1, 2, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
