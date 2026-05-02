package kampus;
class Dosen extends Person
        implements Aktivitas {

    private String matkul;

    public Dosen(String nama, String matkul) {
        super(nama);
        this.matkul = matkul;
    }

    @Override
    void displayInfo() {
        System.out.println("Dosen     : " + nama);
        System.out.println("Matkul    : " + matkul);
    }

    @Override
    public void aktivitas() {
        System.out.println(nama + " sedang mengajar");
    }
}