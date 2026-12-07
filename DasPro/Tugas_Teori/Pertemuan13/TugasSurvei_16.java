import java.util.Scanner;
public class TugasSurvei_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] survei = new int[10][6];
        double[] totalResponden = new double[10];
        double[] totalPertanyaan = new double[6];
        double totalKeseluruhan = 0;

        // Hasil survei (nilai harus 1-5)
        System.out.println("=== INPUT HASIL SURVEI ===");
        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                do {
                    System.out.print("Responden " + (i + 1) + ", pertanyaan " + (j + 1) + ": ");
                    survei[i][j] = input.nextInt();
                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Error! Nilai harus 1-5");
                    }
                } while (survei[i][j] < 1 || survei[i][j] > 5);

                totalResponden[i] += survei[i][j];
                totalPertanyaan[j] += survei[i][j];
                totalKeseluruhan += survei[i][j];
            }
        }

        System.out.println();
        System.out.println("=== H A S I L  S U R V E I ===");

        //Rata-rata setiap responden
        System.out.println("Rata-rata setiap responden:");
        for (int i = 0; i < survei.length; i++) {
            System.out.printf("  Responden ke-%d   : %.2f%n",
                    (i + 1), totalResponden[i] / survei[i].length);
        }

        //Rata-rata setiap pertanyaan
        System.out.println();
        System.out.println("Rata-rata setiap pertanyaan:");
        for (int j = 0; j < survei[0].length; j++) {
            System.out.printf("  Pertanyaan ke-%d  : %.2f%n",
                    (j + 1), totalPertanyaan[j] / survei.length);
        }

        //Rata-rata keseluruhan
        System.out.println();
        System.out.printf("Rata-rata keseluruhan : %.2f%n", totalKeseluruhan / (10 * 6));

        input.close();
    }
}

