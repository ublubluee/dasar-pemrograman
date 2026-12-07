import java.util.Scanner;
public class NilaiMhs_16 {
    public static double hitungNilaiAkhir(double kuis, double UTS, double UAS, double rataTugas) {
        return (0.35 * kuis) + (0.15 * UTS) + (0.30 * UAS) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner input, String label) {
        double nilai;
        do {
            System.out.print("Nilai " + label + "(0-100): ");
            nilai = input.nextDouble();

            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
            }

        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            jumlahMahasiswa++;
            System.out.println("\n==== MAHASISWA " + jumlahMahasiswa + " ====");
            System.out.print("Nama Mahasiswa: ");
            String nama = input.nextLine();
        
            double kuis = inputNilaiValid(input, "Kuis");
            double UTS = inputNilaiValid(input, "UTS");
            double UAS = inputNilaiValid(input, "UAS");

            double[] nilaiTugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                nilaiTugas[i] = inputNilaiValid(input, "Tugas ke-" + (i + 1));
                totalTugas += nilaiTugas[i];
            }
            double rataTugas = totalTugas / nilaiTugas.length;

            double nilaiAkhir = hitungNilaiAkhir(kuis, UTS, UAS, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\n==== HASIL NILAI ====");
            System.out.println("Nama Mahasiswa: " + nama);
            System.out.println("Rata-Rata Tugas: " + rataTugas);
            System.out.println("Nilai Akhir: " + nilaiAkhir);
            System.out.println("Status: " + status);

            do {
                System.out.print("\nTambah Mahasiswa? (y/t): ");
                tambah = input.next();
                input.nextLine(); // Membersihkan sisa newline setelah input y/t

                if (!tambah.equalsIgnoreCase("y") && !tambah.equalsIgnoreCase("t")) {
                    System.out.println("Input tidak valid, silakan masukkan 'y' atau 't'.");
                }
                
            } while (!tambah.equalsIgnoreCase("y") && !tambah.equalsIgnoreCase("t"));
        } while (tambah.equalsIgnoreCase("y"));
        

        System.out.println("\n==== REKAPITULASI ====");
        System.out.println("Jumlah Mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus: " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);

        input.close();
    }
}