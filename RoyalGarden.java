public class RoyalGarden {

    // Fungsi untuk menghitung pendapatan satu cabang
    public static int hitungPendapatan(int[] stok, int[] harga) {
        int total = 0;

        for (int i = 0; i < stok.length; i++) {
            total += stok[i] * harga[i];
        }
        return total;
    }

    public static String cekStatus(int pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }

    public static void main(String[] args) {
        int[] harga = {75000, 50000, 60000, 10000}; // 0 = Aglonema, 1 = Keladi, 2 = Alocasia, 3 = Mawar

        // baris = cabang, kolom = jenis bunga
        int[][] stok = {
            {10, 5, 15, 7},  // RoyalGarden 1
            {6, 11, 9, 12},  // RoyalGarden 2
            {2, 10, 10, 5},  // RoyalGarden 3
            {5, 7, 12, 9}    // RoyalGarden 4
        };

        for (int i = 0; i < stok.length; i++) {

            int pendapatan = hitungPendapatan(stok[i], harga);
            String status = cekStatus(pendapatan);

            System.out.println("RoyalGarden " + (i + 1));
            System.out.println("Pendapatan : Rp " + pendapatan);
            System.out.println("Status     : " + status);
            System.out.println("--------------------------");
        }
    }
}
