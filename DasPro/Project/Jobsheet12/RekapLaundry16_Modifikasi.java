import java.util.Scanner;
public class RekapLaundry16_Modifikasi {
    static void inputDataCucian(Scanner input, int[][] data, String[] namaLayanan, String[] namaHari) {
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) - " + namaLayanan[i] + ":");
            for (int j = 0; j < namaHari.length; j++) {
                System.out.print("  " + namaHari[j] + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilRekap(int[][] data, String[] namaLayanan, int[] hargaPerKg, String[] namaHari) {
        System.out.println("\n=== REKAP BERAT CUCIAN ===");
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("Layanan: " + namaLayanan[i] + " (Rp" + hargaPerKg[i] + "/kg)");
            for (int j = 0; j < namaHari.length; j++) {
                System.out.println("  " + namaHari[j] + ": " + data[i][j] + " kg");
            }
            System.out.println("  Total berat: " + totalPerLayanan(data, i) + " kg");
        }
    }

    static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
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
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = input.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = input.nextInt();
        input.nextLine();

        String[] namaLayanan = new String[jmlLayanan];
        int[] hargaPerKg = new int[jmlLayanan];
        String[] namaHari = new String[jmlHari];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = input.nextLine();
            System.out.print("Harga per kg: ");
            hargaPerKg[i] = input.nextInt();
            input.nextLine();
        }

        for (int j = 0; j < jmlHari; j++) {
            namaHari[j] = "Hari ke-" + (j + 1);
        }

        inputDataCucian(input, data, namaLayanan, namaHari);
        tampilRekap(data, namaLayanan, hargaPerKg, namaHari);
        tampilLayananTertinggi(data, namaLayanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxHariSibuk]);
        tampilPendapatan(data, namaLayanan, hargaPerKg);
        
        input.close();
    }
} 