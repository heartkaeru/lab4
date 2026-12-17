package bmi;

public class PersonDemo {
    public static void main(String[] args) {
        Person[] people = {
                new Athlete("Алексей", 85, 1.80, 48.5),
                new Athlete("Дмитрий", 92, 1.85, 52),
                new Patient("Мария", 60, 1.68, 45),
                new Patient("Иван", 110, 1.75, 62)
        };

        double bmiTotal = 0;
        for (Person person : people) {
            System.out.println(person.getInfo());
            System.out.println(person);
            bmiTotal += person.calculateBmi();
        }
        System.out.printf("Средний ИМТ: %.2f%n", bmiTotal / people.length);

        Person first = new Athlete("Алексей", 85, 1.80, 48.5);
        Person same = new Athlete("Алексей", 85, 1.80, 48.5);
        System.out.println("Объекты равны: " + first.equals(same));
        System.out.println("Хэш-коды равны: " + (first.hashCode() == same.hashCode()));
    }
}
