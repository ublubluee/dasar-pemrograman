public class RekapLaundry16 {
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilanRekap(int[][] data, String[] namaLayanan, int[] hargaPerKg, String[] namaHari) {
        System.out.println("=== REKAP BERAT CUCIAN ===");
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("Layanan: " + namaLayanan[i] + " (Rp" + hargaPerKg[i] + "/kg)");
            for (int j = 0; j < namaHari.length; j++) {
                System.out.println("  " + namaHari[j] + ": " + data[i][j] + " kg");
            }
            System.out.println("  Total berat: " + totalPerLayanan(data, i) + " kg");
        }
    }

    static void layananTertinggi(int[][] data, String[] namaLayanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < namaLayanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan terberat: " + namaLayanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN ===");
        long totalPendapatan = 0;

        for (int i = 0; i < namaLayanan.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(namaLayanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        tampilanRekap(data, namaLayanan, hargaPerKg, namaHari);
        layananTertinggi(data, namaLayanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxHariSibuk]);

        tampilPendapatan(data, namaLayanan, hargaPerKg);
    }
}