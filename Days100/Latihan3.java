package Days100;

import java.util.Scanner;

public class latihan3 {
    double hitungRataRata(int n1, int n2, int n3) {
        return (n1 + n2 + n3) / 3.0;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        latihan3 rr = new latihan3();

        System.out.print("Masukkan nilai 1: ");
        int n1 = in.nextInt();
        System.out.print("Masukkan nilai 2: ");
        int n2 = in.nextInt();
        System.out.print("Masukkan nilai 3: ");
        int n3 = in.nextInt();

        double hasil = rr.hitungRataRata(n1, n2, n3);
        System.out.println("Rata-rata nilai = " + hasil);
        in.close();
    }
}
