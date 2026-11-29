package Days089;

public class latihan1 {
    public static int hitungLuas(int sisi) {
        int luas = sisi * sisi;
        return luas;
    }
    public static void main(String[] args) {
        int luas = hitungLuas(5);
        System.out.println("Luas persegi : " + luas);
    }
}
