package Days095;

import java.util.Scanner;

public class latihan3 {
    static double hitungRataRata(int tugas, int uts, int uas) {
        return (tugas + uts + uas) / 3.0;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = in.nextLine();
        System.out.print("Masukkan nilai tugas: ");
        int tugas = in.nextInt();
        System.out.print("Masukkan nilai UTS: ");
        int uts = in.nextInt();
        System.out.print("Masukkan nilai UAS: ");
        int uas = in.nextInt();

        double rataRata = hitungRataRata(tugas, uts, uas);

        System.out.println("\n===== HASIL NILAI MAHASISWA =====");
        System.out.println("Nama :" + nama);
        System.out.println("Nilai Tugas :" + tugas);
        System.out.println("Nilai UTS :" + uts);
        System.out.println("Nilai UAS :" + uas);
        System.out.println("Rata-rata :" + rataRata);

        in.close();
    }
}
