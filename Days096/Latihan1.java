package Days096;

import java.util.Scanner;

public class Latihan1 {
    public static int luasPersegi(int sisi) {
       int  luas = sisi*sisi;
       System.out.println("Luas Persegi :"+ luas +" cm2");
       return luas;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan panjang sisi :" );
        int sisi = in.nextInt();
        
        System.out.println("===== LUAS PERSEGI ===== ");
        System.out.println("Panjang sisi :" + sisi);
        luasPersegi(sisi);

        in.close();
    }
}
