import java.util.Objects;

class Person {
    private String name;
    private double weight; // в кг
    private double height; // в метрах

    public Person(String name, double weight, double height) {
        if (weight <= 0 || height <= 0) {
            throw new IllegalArgumentException("Вес и рост должны быть больше нуля!");
        }
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public double calculateBmi() {
        return weight / (height * height);
    }

    public String getInfo() {
        return String.format("Человек: %s, Вес: %.1f кг, Рост: %.2f м, %s",
                name, weight, height, getBmiCategory());
    }

    public String getBmiCategory() {
        double bmi = calculateBmi();
        if (bmi < 18.5) {
            return String.format("ИМТ: %.2f (Дефицит массы)", bmi);
        } else if (bmi <= 24.9) {
            return String.format("ИМТ: %.2f (Норма)", bmi);
        } else if (bmi <= 29.9) {
            return String.format("ИМТ: %.2f (Избыточный вес)", bmi);
        } else {
            return String.format("ИМТ: %.2f (Ожирение)", bmi);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Double.compare(person.weight, weight) == 0 &&
                Double.compare(person.height, height) == 0 &&
                Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weight, height);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', weight=" + weight + ", height=" + height + "}";
    }
}

class Athlete extends Person {
    private double musclePercent;

    public Athlete(String name, double weight, double height, double musclePercent) {
        super(name, weight, height);
        if (musclePercent < 0 || musclePercent > 100) {
            throw new IllegalArgumentException("Процент мышц должен быть от 0 до 100!");
        }
        this.musclePercent = musclePercent;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", Мышечная масса: %.1f%% (Спортсмен)", musclePercent);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Athlete athlete = (Athlete) o;
        return Double.compare(athlete.musclePercent, musclePercent) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), musclePercent);
    }

    @Override
    public String toString() {
        return "Athlete{" + super.toString() + ", musclePercent=" + musclePercent + "}";
    }
}

class Patient extends Person {
    private int age; // возраст

    public Patient(String name, double weight, double height, int age) {
        super(name, weight, height);
        if (age <= 0) {
            throw new IllegalArgumentException("Возраст должен быть положительным!");
        }
        this.age = age;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", Возраст: %d лет (Пациент)", age);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Patient patient = (Patient) o;
        return age == patient.age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), age);
    }

    @Override
    public String toString() {
        return "Patient{" + super.toString() + ", age=" + age + "}";
    }
}

public class TaskThree {
    public static void main(String[] args) {
        System.out.println("Проверка параметров");
        try {
            new Person("Невалидный", -10, 1.75);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        Person[] people = new Person[4];
        people[0] = new Athlete("Алексей", 85.0, 1.80, 48.5);
        people[1] = new Athlete("Дмитрий", 92.0, 1.85, 52.0);
        people[2] = new Patient("Мария", 60.0, 1.68, 45);
        people[3] = new Patient("Иван", 110.0, 1.75, 62);

        for (Person p : people) {
            System.out.println(p.getInfo());
        }

        System.out.println("\nМетод toString()");
        for (Person p : people) {
            System.out.println(p.toString());
        }

        System.out.println("\nМетоды equals() И hashCode()");
        Person p1 = new Athlete("Алексей", 85.0, 1.80, 48.5);
        Person p2 = new Athlete("Алексей", 85.0, 1.80, 48.5);
        Person p3 = new Athlete("Алексей", 85.0, 1.80, 30.0); // другой % мышц

        System.out.println("p1.equals(p2) (одинаковые данные): " + p1.equals(p2));
        System.out.println("p1.equals(p3) (разные данные): " + p1.equals(p3));
        System.out.println("Хэш-код p1: " + p1.hashCode());
        System.out.println("Хэш-код p2: " + p2.hashCode());
    }
}