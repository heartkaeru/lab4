package bmi;

import java.util.Objects;

public class Athlete extends Person {
    private final double musclePercent;

    public Athlete(String name, double weight, double height, double musclePercent) {
        super(name, weight, height);
        if (!Double.isFinite(musclePercent) || musclePercent < 0 || musclePercent > 100) {
            throw new IllegalArgumentException("Процент мышц должен быть от 0 до 100");
        }
        this.musclePercent = musclePercent;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", мышечная масса %.1f%%", musclePercent);
    }

    @Override
    public boolean equals(Object object) {
        if (!super.equals(object)) return false;
        Athlete athlete = (Athlete) object;
        return Double.compare(musclePercent, athlete.musclePercent) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), musclePercent);
    }
}
