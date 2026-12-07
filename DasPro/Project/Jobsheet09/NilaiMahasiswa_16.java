import java.util.Scanner;
public class NilaiMahasiswa_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyaknya nilai mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

        int[] nilaiMahasiswa = new int[jumlahMahasiswa];
        int total = 0;

        for (int i = 0; i < nilaiMahasiswa.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMahasiswa[i] = input.nextInt();
            total += nilaiMahasiswa[i];
        }

        int tertinggi = nilaiMahasiswa[0];
        int terendah = nilaiMahasiswa[0];
        for (int i = 1; i < nilaiMahasiswa.length; i++) {
            if (nilaiMahasiswa[i] > tertinggi) {
                tertinggi = nilaiMahasiswa[i];
            }
            if (nilaiMahasiswa[i] < terendah) {
                terendah = nilaiMahasiswa[i];
            }
        }

        double rataRata = (double) total / nilaiMahasiswa.length;

        System.out.println("\n=== REKAP NILAI MAHASISWA ===");
        System.out.printf("Rata-Rata Nilai: %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi: " + tertinggi);
        System.out.println("Nilai Terendah: " + terendah);

        System.out.println("===== STATUS KELULUSAN =====");
        for (int i = 0; i < nilaiMahasiswa.length; i++) {
            String status = (nilaiMahasiswa[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiMahasiswa[i] + " (" + status + ")");
        }

        input.close();
    }
}
