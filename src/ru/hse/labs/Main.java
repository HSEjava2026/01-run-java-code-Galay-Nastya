package ru.hse.labs;
import ru.hse.labs.second.Person;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Настя", 20);

        System.out.println(person.getName());
        System.out.println(person.getAge());

    }
}
