import java.util.ArrayList;
import java.util.Scanner;

public class MainKampus {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Person> listPerson =
                new ArrayList<>();

        System.out.print("Jumlah Mahasiswa : ");
        int jm = input.nextInt();
        input.nextLine();

        // Input Mahasiswa
        for (int i = 0; i < jm; i++) {

            System.out.println("\nData Mahasiswa " + (i + 1));

            System.out.print("Nama : ");
            String nama = input.nextLine();

            System.out.print("NIM  : ");
            String nim = input.nextLine();

            MahasiswaKampus m =
                    new MahasiswaKampus(nama, nim);

            listPerson.add(m);
        }

        System.out.print("\nJumlah Dosen : ");
        int jd = input.nextInt();
        input.nextLine();

        // Input Dosen
        for (int i = 0; i < jd; i++) {

            System.out.println("\nData Dosen " + (i + 1));

            System.out.print("Nama    : ");
            String nama = input.nextLine();

            System.out.print("Matkul  : ");
            String mk = input.nextLine();

            Dosen d = new Dosen(nama, mk);

            listPerson.add(d);
        }

        // Output
        System.out.println("\n===== DATA KAMPUS =====");

        for (Person p : listPerson) {

            p.displayInfo();

            if (p instanceof Aktivitas) {
                ((Aktivitas) p).aktivitas();
            }

            System.out.println();
        }

        // Generic
        DataKampus<String> kampus =
                new DataKampus<>();

        kampus.setData("Universitas EduSmart");

        System.out.println("Nama Kampus : "
                + kampus.getData());

        input.close();
    }
}