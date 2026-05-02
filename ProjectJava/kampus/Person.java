package kampus;
abstract class Person {

    protected String nama;

    public Person(String nama) {
        this.nama = nama;
    }

    abstract void displayInfo();
}