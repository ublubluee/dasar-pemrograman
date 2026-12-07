import java.util.Scanner;
public class Internet_16 {
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0; 
        }
        return total / jumlahBerhasil;
    }

    public static String statusKoneksi(double rataRata) {
        if (rataRata >= 20) {
            return "Koneksi Internet Layak";
        } else {
            return "Koneksi Internet Tidak Layak";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = input.nextDouble();

            if (hasilUji[i] < 20) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = statusKoneksi(rataRata);

        System.out.println("Jumlah Uji Gagal: " + jumlahGagal);
        System.out.println("Rata-rata hasil uji: " + rataRata + " Mbps");
        System.out.println("Status koneksi: " + status);

        input.close();
    }
}
