package Days092;

import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan Jumlah orang : ");
        double J = in.nextDouble();
        double M = 4;

        double Jumlah = J / M;

        System.out.println("Jumlah Mobil yang dibutuhkan :"+ Math.ceil(Jumlah));

        in.close();
    }   
}
