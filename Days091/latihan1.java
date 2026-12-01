package Days091;

public class latihan1 {
    public static int hitungluas(int sisi) {
        int luas = sisi * sisi;
        return  luas;
    }
    public static void main(String[] args) {
        int hasil1 = hitungluas(5);
        int hasil2 = hitungluas(8);

        System.out.println("Luas Pertama: " + hasil1);
        System.out.println("Luas kedua: " + hasil2);
    }
}
