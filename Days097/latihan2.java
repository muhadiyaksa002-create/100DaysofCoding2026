package Days097;

import java.util.Scanner;

public class latihan2 {
     static int hitungFaktorial(int angka) {
        if (angka == 0 || angka == 1) {
            return 1;
        }
        return angka * hitungFaktorial(angka - 1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = in.nextInt();
        if (angka < 0) {
            System.out.println("Angka tidak boleh negatif!");
        } else {
            System.out.println("Hasil faktorial = " + hitungFaktorial(angka));
        }
        
        in.close();
    }
}
