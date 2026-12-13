import java.util.Scanner;
public class Percobaan2_16 {
    Scanner input = new Scanner(System.in);
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y-1));
        }
    }

    static void cetakDeret(int x, int y) {
        for (int i = 1; i <= y; i++) {
            System.out.print(x + "x");
        }
        System.out.print("1 = " + hitungPangkat(x,y));
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();

        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();
        
        System.out.println("Fungsi Rekursif: " + hitungPangkat(bilangan, pangkat));
        System.out.println("Fungsi Iteratif: " + hitungPangkatIteratif(bilangan, pangkat));

        input.close();
    }
}
