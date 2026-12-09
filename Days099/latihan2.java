import java.util.Scanner;

public class latihan2 {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan batas angka: ");
        int n = in.nextInt();

        for (int angka = 2; angka <= n; angka++) {
            boolean prima = true;
            for (int i = 2; i < angka; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(angka + " ");
            }
        }
        in.close();
    }
}
