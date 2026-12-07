import java.util.Scanner;
public class Pegawai_16 {
    public static int cariJamTerbanyak(int[] jamKerja) {
        
        int maks = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > maks) {
                maks = jamKerja[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLemburi(int totalJam) {
        if (totalJam > 40) {
            return "Lembur";
        } else {
            return "Tidak Lembur";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();
        input.nextLine(); // Membersihkan newline setelah membaca integer

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalJamPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\n==== P E G A W A I " + (i + 1) + " ====");
            System.out.print("\nNama Pegawai: ");
            namaPegawai[i] = input.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Masukkan jam kerja " + namaPegawai[i] + " pada hari ke-" + (j + 1) + ": ");
                    jam = input.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);

                jamKerja[i][j] = jam;
                totalJamPerHari[j] += jam;
            }
            input.nextLine(); // Membersihkan newline setelah membaca integer
        }

        System.out.println("\n=== REKAP JAM KERJA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }


            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLemburi(totalJam);

            System.out.println("Nama Pegawai: " + namaPegawai[i]);
            System.out.println("Total Jam Kerja: " + totalJam);
            System.out.println("Jam Terbanyak dalam Sehari: " + jamTerbanyak);
            System.out.println("Status: " + statusLembur);

            if (i < jumlahPegawai - 1) {
                System.out.println();
            }
        }

        int indeksHariTertinggi = 0;
        for (int j = 1; j < 5; j++) {   
            if (totalJamPerHari[j] > totalJamPerHari[indeksHariTertinggi]) {
                indeksHariTertinggi = j;
            }
        }

        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalJamPerHari[j] + " jam");
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + (indeksHariTertinggi + 1) + " (" + totalJamPerHari[indeksHariTertinggi] + " jam)");

        input.close();
    }
}