import java.util.Scanner;
public class SoalUts1 {
    public static void main(String[] args) {
        Scanner japar = new Scanner(System.in);
        

        System.out.print("Masukan gaji pokok = ");
        float Gpokok = japar.nextFloat();
    

        System.out.print("Masukan tunjangan transport =");
        float Ttransport = japar.nextFloat();

        System.out.print("Masukan tunjangan makan =");
        float Tmakan = japar.nextFloat();

        double potonganKesehatan = 0.1 * Gpokok;

        double gajiBersih = (Gpokok + Ttransport + Tmakan) - potonganKesehatan;
        
        System.out.println("Hasil Gaji Bersih = " + gajiBersih);

    }
}