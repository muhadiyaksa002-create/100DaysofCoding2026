package Days093;

import java.util.Scanner;

public class Latihan3 {
    static void nilaiMahasiswa(String nama, int nilaiTugas, int nilaiUTS, int nilaiUAS) {
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = in.nextLine();
        System.out.print("Masukkan nilai tugas: ");
        int nilaiTugas = in.nextInt();
        System.out.print("Masukkan nilai UTS: ");
        int nilaiUTS = in.nextInt();
        System.out.print("Masukkan nilai UAS: ");
        int nilaiUAS = in.nextInt();

        System.out.println("===== NILAI MAHASISWA =====");
        nilaiMahasiswa(nama, nilaiTugas, nilaiUTS, nilaiUAS);

        in.close();
    }
}
