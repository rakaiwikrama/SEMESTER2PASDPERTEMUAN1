import java.util.Scanner;

public class HitungIPSemester {
    public static double konversiNilai(String huruf) {
        switch (huruf.toUpperCase()) {
            case "A":  return 4.0;
            case "B+": return 3.5;
            case "B":  return 3.0;
            case "C+": return 2.5;
            case "C":  return 2.0;
            case "D":  return 1.0;
            case "E":  return 0.0;
            default:   return -1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMK = input.nextInt();
        input.nextLine(); 

        double totalBobot = 0;
        int totalSKS = 0;

        System.out.println("\n=== Input Data Mata Kuliah ===");

        for (int i = 1; i <= jumlahMK; i++) {
            System.out.print("\nNama Mata Kuliah ke-" + i + " : ");
            String namaMK = input.nextLine();

            System.out.print("Bobot SKS : ");
            int sks = input.nextInt();
            input.nextLine();

            System.out.print("Nilai Huruf : ");
            String nilaiHuruf = input.nextLine();

            double nilaiSetara = konversiNilai(nilaiHuruf);

            if (nilaiSetara == -1) {
                System.out.println("Nilai huruf tidak valid!");
                return;
            }

            totalBobot += (nilaiSetara * sks);
            totalSKS += sks;
        }

        double ip = totalBobot / totalSKS;

        System.out.println("\n==============================");
        System.out.printf("IP Semester Anda : %.2f\n", ip);
    }
}
