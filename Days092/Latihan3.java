package Days092;

import java.util.Scanner;

public class latihan3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka pertama : ");
        double S = in.nextDouble();
        System.out.print("Masukkan angka kedua : ");
        double D = in.nextDouble();
        System.out.print("Masukkan angka ketiga : ");
        double T = in.nextDouble();

        System.out.println("Angka :"+ S);
        System.out.println("Ceil :"+ Math.ceil(S));
        System.out.println("Floor :"+ Math.floor(S));
        System.out.println("Round :"+ Math.round(S));
        System.out.println();
        
        System.out.println("Angka :"+D);
        System.out.println("Ceil :"+ Math.ceil(D));
        System.out.println("Floor :"+ Math.floor(D));
        System.out.println("Round :"+ Math.round(D));
        System.out.println();
        
        System.out.println("Angka :"+T);
        System.out.println("Ceil :"+ Math.ceil(T));
        System.out.println("Floor :"+ Math.floor(T));
        System.out.println("Round :"+ Math.round(T));
    }
}
