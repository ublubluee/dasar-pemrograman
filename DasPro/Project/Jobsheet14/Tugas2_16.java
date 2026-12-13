import java.util.Scanner;
public class Tugas2_16 {
    static double hitungDiskon(double harga, int tahap, int tahapSekarang) {
        if (tahapSekarang > tahap) {
            return harga;
        } else {
            double hargaSetelahDiskon = harga * 0.9; // Diskon 10%
            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f\n", tahapSekarang, hargaSetelahDiskon);
            return hitungDiskon(hargaSetelahDiskon, tahap, tahapSekarang + 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = input.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = input.nextInt();

        double hargaAkhir = hitungDiskon(hargaAwal, jumlahTahap, 1);
        System.out.printf("Harga akhir: Rp%.2f\n", hargaAkhir);

        input.close();
    }
}