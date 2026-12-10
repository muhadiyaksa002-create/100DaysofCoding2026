package Days100;

import java.util.Scanner;

public class latihan2 {
    int hitungLuas(int P, int L){
        return P*L;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        latihan2 LL = new latihan2();

        System.out.print("Masukkan panjang :");
        int P = in.nextInt();
        System.out.print("Masukkan Lebar :");
        int L = in.nextInt();

        int Hasil = LL.hitungLuas(P, L);
        System.out.println("Luas persegi panjang = " + Hasil);

        in.close();
    }
}
