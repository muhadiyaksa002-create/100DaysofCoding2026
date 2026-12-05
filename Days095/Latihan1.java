package Days095;

import java.util.Scanner;

public class latihan1 {
    public static  int Tambah(int a1, int a2){
        int total = a1+a2;
        System.out.println("Penjumlahan :"+ (total));
        return total;
    }
    public static  int kurang(int a1, int a2){
        int total = a1-a2;
        System.out.println("pengurangan :"+ (total));
        return total;
    }
    public static  int kali(int a1, int a2){
        int total = a1*a2;
        System.out.println("perkalian :"+ (total));
        return total;
    }
    public static  double bagi(double a1, double a2){
        double total = a1/a2;
        System.out.println("pembagian :"+ (total));
        return total;
    }
   
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan angka pertama: ");
        int a1 = in.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int a2 = in.nextInt();
        
        System.out.println("===== HASIL PERHITUNGAN ===== ");
        Tambah(a1,a2);
        kurang(a1,a2);
        kali(a1,a2);
        bagi(a1,a2);
        
        in.close();
    }
}
