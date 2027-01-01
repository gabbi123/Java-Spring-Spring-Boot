public class References {
    public static void Update(Person p) { p.name = "updated " + p.name; }
    public static void main(String[] args) {
        Person ramesh = new Person("Ramesh");
        System.out.println(ramesh.name);
        Update(ramesh);
        System.out.println("After update");
        System.out.println(ramesh.name);
    }
}

class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}
