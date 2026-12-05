package Days095;

import java.util.Scanner;

public class latihan2 {
    public static int hitungTotal(int harga, int jumlah){
        int TotalBelanjaan = harga * jumlah;
        System.out.println("Total belanjaan :"+ "Rp"+TotalBelanjaan );
        return TotalBelanjaan;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang :");
        String nama = in.nextLine();
        System.out.print("Masukkan harga satuan :");
        int harga = in.nextInt();
        System.out.print("Masukkan Jumlah barang :");
        int jumlah = in.nextInt();

        System.out.println("===== TOTAL BELANJA ===== ");
        System.out.println("Nama barang :" +nama);
        System.out.println("Harga satuan: "+harga);
        System.out.println("Jumlah : "+jumlah);
        hitungTotal(harga, jumlah);

        in.close();
    }
}
