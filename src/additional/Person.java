package additional;

public class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void increaseAge(int years) {
        this.age += years;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}