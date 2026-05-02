package kampus;
class MahasiswaKampus extends Person
        implements Aktivitas {

    private String nim;

    public MahasiswaKampus(String nama, String nim) {
        super(nama);
        this.nim = nim;
    }

    public String getNim() {
        return nim;
    }

    @Override
    void displayInfo() {
        System.out.println("Mahasiswa : " + nama);
        System.out.println("NIM       : " + nim);
    }

    @Override
    public void aktivitas() {
        System.out.println(nama + " sedang belajar");
    }
}