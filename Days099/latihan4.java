public class latihan3 {
  public static void main(String[] args) {
        for (int angka = 2; angka <= 50; angka++) {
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
    }
}

