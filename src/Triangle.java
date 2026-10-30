//TIP Чтобы <b>запустить</b> код, нажмите <shortcut actionId="Run"/> или
// нажмите на значок <icon src="AllIcons.Actions.Execute"/> на полях.
public class Triangle {
    private double x1,y1,x2,y2,x3,y3;

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3){
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;

        double[] sides = getSides();
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }
    }
    public double[] getSides() {
        double a = Math.hypot(x2 - x1, y2 - y1);
        double b = Math.hypot(x3 - x2, y3 - y2);
        double c = Math.hypot(x1 - x3, y1 - y3);

        return new double[]{a, b, c};
    }

    public double getPerimeter(){
        double[] sides = getSides();
        return sides[0] + sides[1] + sides[2];
    }

    public double getArea(){
        double[] sides = getSides();
        return sides[0] * sides[1] * sides[2];
    }

    public static void main(String[] args) {
        Triangle t1 = new Triangle(0, 0, 3, 0, 0, 4);

        System.out.println("Периметр t1: " + t1.getPerimeter());
        System.out.println("Площадь t1: " + t1.getArea());

        try {
            Triangle t2 = new Triangle(0, 0, 1, 1, 2, 2);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

