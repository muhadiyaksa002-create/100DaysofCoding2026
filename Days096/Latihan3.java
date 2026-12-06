package Days096;

import java.util.Scanner;

public class Latihan3 {
     public static int luasPersegi(int sisi) {
        return sisi* sisi;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan sisi persegi pertama: ");
        int sisi1 = in.nextInt();
        System.out.print("Masukkan sisi persegi kedua: ");
        int sisi2 = in.nextInt();
        System.out.print("Masukkan sisi persegi ketiga: ");
        int sisi3 = in.nextInt();

        int luas1 = luasPersegi(sisi1);
        int luas2 = luasPersegi(sisi2);
        int luas3 = luasPersegi(sisi3);

        int Total = luas1+luas2+luas3;

        System.out.println("===== HASIL PERHITUNGAN =====");
        System.out.println("Luas Persegi Pertama : " + luas1 + " cm2");
        System.out.println("Luas Persegi Kedua : " + luas2 + " cm2");
        System.out.println("Luas Persegi Kedua : " + luas3 + " cm2");
        System.out.println("Total Luas : " + Total + " cm2");
        in.close();
    }
}
