public class PassByValueReference {
    static class Person {
        String name;
        Person(String name) {
            this.name = name;
        }
    }

    static void ChangePrimitive(int a) {
        a = 100;
    }

    static void ChangeObject(Person p) {
        p.name = "Updated Ramesh";
    }

    static void ReassignObject(Person p) {
        p = new Person("New Ramesh");
    }

    public static void main(String[] args) {
        int a = 10;

        Person person = new Person("Ramesh");

        ChangePrimitive(a);
        ChangeObject(person);
        ReassignObject(person);

        System.out.println(a);
        System.out.println(person.name);
    }
}

