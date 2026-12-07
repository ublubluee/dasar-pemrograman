public class Contoh1Togamas_16 {
    public static void main(String[] args) {

        int[][] penjualan = {
            {2, 8, 6}, // Cabang Dieng
            {7, 3, 6}, // Cabang Soehat
            {4, 6, 5}  // Cabang Sengkaling
        }; 

        String[] namaCabang = {"Dieng", "Soehat", "Sengkaling"};
        int totalKeseluruhan = 0;

        System.out.println("==================================================");
        System.out.println("       TABEL LAPORAN PENJUALAN BUKU TOGAMAS      ");
        System.out.println("==================================================");
        System.out.printf("%-12s | %-7s | %-7s | %-7s | %-5s\n", "Nama Cabang", "Buku 1", "Buku 2", "Buku 3", "Total");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < penjualan.length; i++) {
            System.out.printf("%-12s | ", namaCabang[i]);
            
            int totalCabang = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.printf("%-7d | ", penjualan[i][j]);
                totalCabang += penjualan[i][j]; // Menjumlahkan per baris
            }
            
            // Cetak total per cabang di ujung kanan baris
            System.out.println(totalCabang);
            totalKeseluruhan += totalCabang;
        }

        System.out.println("--------------------------------------------------");
        // Total Per Jenis Buku
        System.out.printf("%-12s | ", "Total Buku");
        int jumlahKolom = penjualan[0].length;
        
        for (int j = 0; j < jumlahKolom; j++) {
            int totalJenisBuku = 0;
            for (int i = 0; i < penjualan.length; i++) {
                totalJenisBuku += penjualan[i][j];
            }
            System.out.printf("%-7d | ", totalJenisBuku);
        }

        // Total Keseluruhan di pojok kanan bawah
        System.out.println(totalKeseluruhan);
        System.out.println("==================================================");
        System.out.println("TOTAL KESELURUHAN PENJUALAN : " + totalKeseluruhan + " buku");
        System.out.println("==================================================");
    }
}