import java.util.Objects;

public class EqualsHashcode {
    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Person p && name.equals(p.name) && age == p.age;
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }

    record PersonRecord(String name, int age) {}

    public static void main(String[] args) {
        Person p1 =  new Person("Ramesh", 34);
        Person p2 = new Person("Ramesh", 34);

        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

        System.out.println(new PersonRecord("Ramesh", 34).equals(new PersonRecord("Ramesh", 34)));
    }
}


