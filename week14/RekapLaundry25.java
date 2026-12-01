package week14;
public class RekapLaundry25 {

    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void tampilData(int[][] data) {
        System.out.printf("%-15s", "Layanan");

        for (String hari : namaHari) {
            System.out.printf("%-10s", hari);
        }

        System.out.printf("%-10s\n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", namaLayanan[i]);

            int total = 0;

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
                total += data[i][j];
            }

            System.out.printf("%-10d\n", total);
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerberat(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }

        System.out.println("Layanan terberat: " + namaLayanan[indeksTerbesar]
                + " (" + totalPerLayanan(data, indeksTerbesar) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\nPendapatan:");

        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];

            System.out.println(namaLayanan[i] + ": Rp " + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("Total: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {

        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        System.out.println("===== REKAP LAUNDRY =====");
        tampilData(data);

        layananTerberat(data);

        System.out.println("Hari tersibuk: " + namaHari[hariTersibuk(data)]);

        hitungPendapatan(data);
    }
}