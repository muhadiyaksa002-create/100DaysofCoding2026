package Days089;

public class latihan2 {
    public static double hitungRatarata(int nilai1, int nilai2, int nilai3) {
        double Rata = (nilai1 + nilai2 + nilai3) / 3.0;
        return Rata;
    }
    public static void main(String[] args) {
        double Rata = hitungRatarata (80, 90, 100);
        System.out.println("Nilai Average : " + Rata);
    }
}

