package Days094;

import java.util.Scanner;

public class latihan3 {
    static void Pembelian(String namaBarang, int jumlah, int hargaSatuan) {
        int totalHarga = jumlah * hargaSatuan;
        System.out.println("===== INFORMASI PEMBELIAN =====");
        System.out.println("Nama Barang  : " + namaBarang);
        System.out.println("Jumlah       : " + jumlah);
        System.out.println("Harga Satuan : Rp" + hargaSatuan);
        System.out.println("Total Harga  : Rp" + totalHarga);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String namaBarang = in.nextLine();
        System.out.print("Masukkan jumlah pembelian: ");
        int jumlah = in.nextInt();
        System.out.print("Masukkan harga satuan: ");
        int hargaSatuan = in.nextInt();

        Pembelian(namaBarang,jumlah,hargaSatuan);

        in.close();
    }
}
