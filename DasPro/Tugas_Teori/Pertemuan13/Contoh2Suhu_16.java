import java.util.Scanner;
public class Contoh2Suhu_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kota = {"Tokyo", "Osaka", "Sapporo", "Fukuoka", "Naha"};
        double[][] suhu = new double[5][7];

        System.out.println("========== D A T A  S U H U ==========");
        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {
                System.out.print("Masukkan suhu di " + kota[i] + " pada hari ke-" + (j + 1) + ": ");
                suhu[i][j] = input.nextDouble();
            }
        }

        double suhuMin = suhu[0][0];
        double suhuMax = suhu[0][0];

        int kotaMin = 0;
        int hariMin = 0;
        int kotaMax = 0;
        int hariMax = 0;

        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {
                if (suhu[i][j] < suhuMin) {
                    suhuMin = suhu[i][j];
                    kotaMin = i;
                    hariMin = j;
                }
                if (suhu[i][j] > suhuMax) {
                    suhuMax = suhu[i][j];
                    kotaMax = i;
                    hariMax = j;
                }
            }
        }

        System.out.println("========== HASIL ANALISIS ==========");
        System.out.println("Suhu terendah: " + suhuMin + " di " + kota[kotaMin] + " pada hari ke-" + (hariMin + 1));
        System.out.println("Suhu tertinggi: " + suhuMax + " di " + kota[kotaMax] + " pada hari ke-" + (hariMax + 1));

        input.close();
    }
}