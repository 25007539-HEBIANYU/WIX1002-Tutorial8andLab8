public class T1Tester {
    public static void main(String[] args) {
        Student student = new Student();
        student.setContactNumber("012-3456789");
        student.displayContactNumber();

        Animal animal = new Animal();
        animal.displayAnimal();

        Animal cat = new Animal("Cat");
        cat.displayAnimal();

        Number number = new Number(20, 40);
        number.displayNumber();
    }
}
