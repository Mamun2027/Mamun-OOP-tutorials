
public class Main {

    public static void main(String[] args) {

        Person p1 = new Person("Mamun", "001");
        Person p2 = new Student("Mamun", "002");
        Person p3 = new Lecturer("Mamun", "003");

        p1.introduce();
        p2.introduce();
        p3.introduce();
    }
}
