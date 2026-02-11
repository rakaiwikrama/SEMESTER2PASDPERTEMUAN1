import java.util.Scanner;

public class JadwalKuliah {
    public static void inputJadwal(String[][] jadwal, int n, Scanner input) {
        for (int i = 0; i < n; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));
            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = input.nextLine();
            System.out.print("Ruang            : ");
            jadwal[i][1] = input.nextLine();
            System.out.print("Hari             : ");
            jadwal[i][2] = input.nextLine();
            System.out.print("Jam              : ");
            jadwal[i][3] = input.nextLine();
        }
    }

    public static void tampilSemua(String[][] jadwal, int n) {
        System.out.println("\n==============================");
        System.out.println("DAFTAR JADWAL KULIAH");
        System.out.println("==============================");
        System.out.printf("%-20s %-20s %-10s %-15s\n",
                "Mata Kuliah", "Ruang", "Hari", "Jam");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-20s %-20s %-10s %-15s\n",
                    jadwal[i][0],
                    jadwal[i][1],
                    jadwal[i][2],
                    jadwal[i][3]);
        }
    }

    public static void cariBerdasarkanHari(String[][] jadwal, int n, String hari) {
        boolean ditemukan = false;

        System.out.println("\nJadwal Hari " + hari + ":");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.println(jadwal[i][0] + " | " +
                                   jadwal[i][1] + " | " +
                                   jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada jadwal pada hari tersebut.");
        }
    }

    public static void cariBerdasarkanMK(String[][] jadwal, int n, String mk) {
        boolean ditemukan = false;

        System.out.println("\nHasil Pencarian Mata Kuliah: " + mk);

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(mk)) {
                System.out.println("Ruang: " + jadwal[i][1]);
                System.out.println("Hari : " + jadwal[i][2]);
                System.out.println("Jam  : " + jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Mata kuliah tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah jadwal kuliah: ");
        int n = input.nextInt();
        input.nextLine();

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal, n, input);

        tampilSemua(jadwal, n);

        System.out.print("\nMasukkan hari yang ingin dicari: ");
        String hari = input.nextLine();
        cariBerdasarkanHari(jadwal, n, hari);

        System.out.print("\nMasukkan nama mata kuliah yang ingin dicari: ");
        String mk = input.nextLine();
        cariBerdasarkanMK(jadwal, n, mk);
    }
}
