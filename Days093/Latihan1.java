package Days093;

import java.util.Scanner;

public class Latihan1 {
    static  void biodata(String nama, int umur, String alamat) {
        System.out.println("Nama: "+ nama);
        System.out.println("Umur: "+umur+ " Tahun");
        System.out.println("Alamat: "+alamat);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = in.nextLine();
        System.out.print("Masukkan umur: ");
        int umur = in.nextInt();
        in.nextLine();
        System.out.print("Masukkan alamat: ");
        String alamat = in.nextLine();
        
        System.out.println("====BIODATA====");
        biodata(nama,umur,alamat);

        in.close();
    }
}
