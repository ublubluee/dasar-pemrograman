import java.util.Scanner;
public class Percobaan3_16 {
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
            // return((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Masukkan saldo awal: ");  
        saldoAwal = input.nextDouble();

        System.out.print("Masukkan Lama Investasi (tahun): ");
        tahun = input.nextInt();

        // System.out.print("Masukkan persentase laba per tahun: ");
        // double persen = input.nextDouble();

        System.out.printf("Jumlah saldo setelah " + tahun + " tahun: %.2f\n", hitungLaba(saldoAwal, tahun));
        
        input.close();
    }
}
