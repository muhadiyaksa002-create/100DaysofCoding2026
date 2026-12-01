package Days091;

public class latihan2 {
    public static String cekKelulusan (int nilai) {
        if (nilai >=75){
            return "lulus";
        }else{
            return "Tidak lulus";
        }
    }
    public static void main(String[] args) {
        String hasil1 = cekKelulusan(85);
        String hasil2 = cekKelulusan(60);

        System.out.println("Mahasiswa 1: "+ hasil1);
        System.out.println("Mahasiswa 2: "+ hasil2);
    }

}
