package Days093;

import java.util.Scanner;

public class Latihan2 {
      static  void biodata(String namaBarang, int jumlah, int harga) {
        System.out.println("Nama Barang: "+ namaBarang);
        System.out.println("Jumlah Barang: "+jumlah);
        System.out.println("Harga Barang: "+"Rp." +harga);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String namaBarang = in.nextLine();
        System.out.print("Masukkan jumlah barang: ");
        int jumlah = in.nextInt();
        in.nextLine();
        System.out.print("Masukkan harga barang: ");
        int harga = in.nextInt();
        
        System.out.println("====DATA BARANG====");
        biodata(namaBarang,jumlah,harga);

        in.close();
}
}

