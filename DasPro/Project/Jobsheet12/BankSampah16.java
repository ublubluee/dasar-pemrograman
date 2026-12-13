import java.util.Scanner;
public class BankSampah16 {
    static double[] inputSetoran(Scanner input, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n===== DATA SETORAN SAMPAH =====");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratSetoran, double hargaPerKg) {
        return beratSetoran * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double hargaPerKg = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        double[] setoran = inputSetoran(input, n);
        tampilSetoran(setoran);

        System.out.println("\n===== SALDO NASABAH =====");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d : Rp%.0f%n", (i + 1), saldo);
        }

        double totalBerat = totalSetoran(setoran);
        int idxTerbanyak = nasabahTerbanyak(setoran);

        System.out.println("\n===== REKAP BANK SAMPAH =====");
        System.out.println("Total berat setoran seluruh nasabah : " + totalBerat + " kg");
        System.out.println("Nasabah dengan setoran terbesar     : Nasabah ke-" + (idxTerbanyak + 1)
                + " (" + setoran[idxTerbanyak] + " kg)");

        input.close();
    }
}