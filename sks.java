import java.util.Scanner;

public class sks {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Kalkulator IPS Semester ===");
        System.out.print("Masukkan jumlah mata kuliah: ");
        int jmlMk = input.nextInt();

        int totalSks = 0;
        double totalBobot = 0.0;

        for (int i = 1; i <= jmlMk; i++) {
            System.out.println("\nMata Kuliah ke-" + i);
            System.out.print("Masukkan bobot SKS: ");
            int sks = input.nextInt();

            System.out.print("Masukkan Nilai Huruf (A/B/C/D/E): ");
            String nilaiHuruf = input.next().toUpperCase();

            double nilaiAngka = 0.0;

            switch (nilaiHuruf) {
                case "A":
                    nilaiAngka = 4.0;
                    break;
                case "B":
                    nilaiAngka = 3.0;
                    break;
                case "C":
                    nilaiAngka = 2.0;
                    break;
                case "D":
                    nilaiAngka = 1.0;
                    break;
                case "E":
                    nilaiAngka = 0.0;
                    break;
                default:
                    System.out.println("Input tidak valid. Nilai dianggap 0 (E).");
                    nilaiAngka = 0.0;
                    break;
            }

            totalSks += sks;
            totalBobot += (nilaiAngka * sks);
        }

        double ips = 0.0;
        if (totalSks > 0) {
            ips = totalBobot / totalSks;
        }

        int sksMaksimal;
        if (ips >= 3.50) {
            sksMaksimal = 24;
        } else if (ips >= 3.00) {
            sksMaksimal = 22;
        } else if (ips >= 2.00) {
            sksMaksimal = 20;
        } else {
            sksMaksimal = 18;
        }

        System.out.println("\n=== Hasil Akhir ===");
        System.out.printf("IPS yang didapatkan          : %.2f\n", ips);
        System.out.println("Beban Belajar (SKS) Maksimal : " + sksMaksimal + " SKS");

        input.close();
    }
}