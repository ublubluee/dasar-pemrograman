import java.util.Scanner;
public class Tugas1_16 {
    static int jumlahRekursif(int n) {
        int sukuKeN = 2 * n;
        if (n == 1) {
            System.out.print(sukuKeN);
            return sukuKeN;
        } else {
            int total = jumlahRekursif(n - 1) + sukuKeN;
            System.out.print(" + " + sukuKeN);
            return total;
        }
    }

    static int jumlahIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = 2 * i;
            total += suku;
            System.out.print(suku + (i < n ? " + " : ""));
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = input.nextInt();

        System.out.println("Rekursif:");
        int hasilRek = jumlahRekursif(n);
        System.out.println(" = " + hasilRek);

        System.out.println("Iteratif:");
        int hasilIter = jumlahIteratif(n);
        System.out.println(" = " + hasilIter);

        input.close();
    }
}