import java.util.Scanner;

public class hitungNilaiMahasiswa {

    public static void main(String[] args) {
        Scanner scann = new Scanner(System.in);
        String nilaiHuruf;
        String keterangan;
        double tugas, kuis, uts, uas;

        
        System.out.println("Program Menghitung Nilai Akhir");
        System.out.println("==================");
        System.out.print("Masukkan nilai Tugas  : ");
        tugas = scann.nextDouble();

        System.out.print("Masukkan nilai Kuis   : ");
        kuis = scann.nextDouble();

        System.out.print("Masukkan nilai UTS    : ");
        uts = scann.nextDouble();

        System.out.print("Masukkan nilai UAS    : ");
        uas = scann.nextDouble();
        System.out.println("====================");
        
        System.out.println("====================");
        if (tugas < 0 || tugas > 100 || kuis < 0 || kuis > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            System.out.println("====================");
            System.out.println("nilai tidak valid");
            System.out.println("====================");
        } else {
            double nilaiAkhir = (0.2 * tugas) + (0.2 * kuis) + (0.3 * uts) + (0.3 * uas);
            
            if (nilaiAkhir > 80 && nilaiAkhir <= 100) {
                nilaiHuruf = "A";
            } else if (nilaiAkhir > 73) {
                nilaiHuruf = "B+";
            } else if (nilaiAkhir > 65) {
                nilaiHuruf = "B";
            } else if (nilaiAkhir > 60) {
                nilaiHuruf = "C+";
            } else if (nilaiAkhir > 50) {
                nilaiHuruf = "C";
            } else if (nilaiAkhir > 39) {
                nilaiHuruf = "D";
            } else {
                nilaiHuruf = "E";
            }
            if (nilaiHuruf.equals("A") || nilaiHuruf.equals("B+") ||
            nilaiHuruf.equals("B") || nilaiHuruf.equals("C+") ||
            nilaiHuruf.equals("C")) {
                
                keterangan = "LULUS";
            } else {
                keterangan = "TIDAK LULUS";
            }

            System.out.println("\nNilai Akhir : " + nilaiAkhir);
            System.out.println("Nilai Huruf : " + nilaiHuruf);
            System.out.println("=====================");
            System.out.println("=====================");
            System.out.println(keterangan);
        }
    }
}
