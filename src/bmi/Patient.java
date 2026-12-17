package bmi;

import java.util.Objects;

public class Patient extends Person {
    private final int age;

    public Patient(String name, double weight, double height, int age) {
        super(name, weight, height);
        if (age <= 0) throw new IllegalArgumentException("Возраст должен быть положительным");
        this.age = age;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", возраст " + age + " лет";
    }

    @Override
    public boolean equals(Object object) {
        if (!super.equals(object)) return false;
        Patient patient = (Patient) object;
        return age == patient.age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), age);
    }
}
