import java.util.Scanner;
public class SoalUts2 {
    public static void main(String[] args) {
        Scanner japar = new Scanner(System.in);
        

        System.out.print("Masukan gaji pokok = ");
        double Gpokok = japar.nextDouble();

        System.out.print("Masukan tunjangan transport =");
        double Ttransport = japar.nextDouble();

        System.out.print("Masukan tunjangan makan =");
        double Tmakan = japar.nextDouble();

        double potongan = 0.1 * Gpokok;

        double gajiBersih = (Gpokok + Ttransport + Tmakan) - potongan;
        
        System.out.println("Hasil Gaji Bersih = " + gajiBersih);

        double GPokok = 0;
        double tTransport = 0;
        double tMakan = 0;
        double gajiBersihPerbulan = 0;
        boolean datayangada = false;

        boolean putar = true;

        while (putar) {

            System.out.println("         MENU     ");
            System.out.println("1. Hitung Gaji Per Bulan");
            System.out.println("2. Hitung Gaji Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Kesehatan Setahun");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih menu diatas: ");
            int pilihan  = japar.nextInt();

            switch (pilihan) {
                case 1: System.err.println("masukan Gaji pokok");
                    Gpokok = japar.nextDouble();

                    System.out.println("Masukkan tunjangan transport: ");
                    tTransport = japar.nextDouble();

                    System.out.println("Masukkan tunjangan makan: ");
                    tMakan = japar.nextDouble();

                    double ptngan = GPokok * 0.10;
                    gajiBersihPerbulan = (GPokok - potongan) + tTransport + tMakan;

                    System.out.println("HASIL GAJI PERBULAN ");
                    System.out.printf("Gaji Bersih Per Bulan: %.2f\n", gajiBersihPerbulan);
                    
                    if (gajiBersihPerbulan < 5000000) {
                        System.out.println("Pendapatan Rendah");
                    } else if (gajiBersihPerbulan <= 10000000) {
                        System.out.println("Pendapatan Sedang");
                    } else {
                        System.out.println("Pendapatan Besar");
                    }
                    datayangada = true;
                    break;
                    case 2:
                    if (!datayangada) {
                        System.out.println("Data gaji bulanan belum tersedia.");
                    } else {
                        System.out.println("\n=== Gaji Per Tahun ===");
                        double gajiTahun = gajiBersihPerbulan * 12;
                        System.out.printf("Total Gaji Bersih Setahun: %.2f\n", gajiTahun);
                        if (gajiBersihPerbulan < 5000000) {
                            System.out.println("Pendapatan Rendah");
                        } else if (gajiBersihPerbulan <= 10000000) {
                            System.out.println("Pendapatan Sedang");
                        } else {
                            System.out.println("Pendapatan Besar");
                        }
                    }
                    break;
                    case 3:
                    if (!datayangada) {
                        System.out.println("Data gaji bulanan belum tersedia.");
                    } else {
                        System.out.println("\n=== Potongan Kesehatan ===");
                        double Pperbulan = GPokok * 0.10;
                        double Ppertahun = Pperbulan * 12;
                        System.out.printf("Total Potongan Kesehatan dalam setahun : %.2f\n", Ppertahun);
                    }
                    break;
                     case 4:
                    System.out.println("Anda keluar dari program.");
                    continue;
                default:
                    System.out.println("pilihan tidak valid ");
            } 
            System.out.print("\nApakah ingin kembali ke menu utama? (iya / tidak ): ");
            String jawab = japar.next().toLowerCase();

            if (!jawab.equals("iya")) { 
                System.out.println("Program selesai.");
            }       
            }
        }
    }

