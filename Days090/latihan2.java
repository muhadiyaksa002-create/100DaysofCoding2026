package Days090;

public class latihan2 {
    public static int  hitungTotal (int harga, int jumlah) {
        int total = harga * jumlah;
        return total;
    }
    public static void main(String[] args) {
        int total1 = hitungTotal(10000, 3);
        int total2 = hitungTotal(15000, 2);

        System.out.println("Total belanjaan pertama :" + total1);
        System.out.println("Total belanjaan kedua :" + total2);
    }
}
