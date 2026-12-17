package bmi;

import java.util.Objects;

public class Person {
    private final String name;
    private final double weight;
    private final double height;

    public Person(String name, double weight, double height) {
        if (name == null || name.trim().isEmpty() || !Double.isFinite(weight) || !Double.isFinite(height)
                || weight <= 0 || height <= 0) {
            throw new IllegalArgumentException("Укажите имя, положительный вес и положительный рост");
        }
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    public double calculateBmi() {
        return weight / (height * height);
    }

    public String getInfo() {
        double bmi = calculateBmi();
        String category;
        if (bmi < 18.5) category = "дефицит массы";
        else if (bmi < 25) category = "норма";
        else if (bmi < 30) category = "избыточный вес";
        else category = "ожирение";
        return String.format("%s, вес %.1f кг, рост %.2f м, ИМТ %.2f (%s)",
                name, weight, height, bmi, category);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + getInfo() + "}";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Person person = (Person) object;
        return Double.compare(weight, person.weight) == 0
                && Double.compare(height, person.height) == 0
                && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weight, height);
    }
}
