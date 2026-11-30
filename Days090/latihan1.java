package Days090;

public class latihan1 {
    public static void  biodata(String nama, int umur, String jurusan){
        System.out.println("Nama :" +nama);
        System.out.println("Umur :" +umur);
        System.out.println("Jurusan :" +jurusan);
    } 
    public static void main(String[] args) {
        biodata("Aksa", 20, "PTI");
        System.out.println();
        biodata("Fika", 19, "Informatika");
    }
}
