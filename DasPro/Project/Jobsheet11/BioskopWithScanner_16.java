import java.util.Scanner;
public class BioskopWithScanner_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("========== M E N U ==========");
            System.out.println("1. Input Data Penonton");
            System.out.println("2. Tampilkan Daftar Penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih Menu: ");
            int menu = input.nextInt();
            input.nextLine(); // Clear buffer

            if (menu == 1) {
                System.out.print("Masukkan Nama: ");
                nama = input.nextLine();
                System.out.print("Masukkan Baris: ");
                baris = input.nextInt();
                System.out.print("Masukkan Kolom: ");
                kolom = input.nextInt();
                input.nextLine(); //Clear buffer

                if (baris < 1 || baris > penonton.length) {
                    System.out.println("Nomor baris tidak valid. Pilih baris antara 1 dan " + penonton.length + "!");
                    continue;
                }
                if (kolom < 1 || kolom > penonton[0].length) {
                    System.out.println("Nomor kolom tidak valid. Pilih kolom antara 1 dan " + penonton[0].length + "!");
                    continue;
                }

                if (penonton[baris - 1][kolom - 1] != null) {
                    System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + ". Silakan pilih kursi lain!");
                    continue;
                }
                
                penonton[baris - 1][kolom - 1] = nama;

                System.out.print("Input penonton lainnya? (y/n): ");
                pilihan = input.nextLine();
                if (pilihan.equalsIgnoreCase("n")) {
                    break;
                }
            } else if (menu == 2) {
                System.out.println("======= Daftar Penonton =======");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                        System.out.print(isi + "\t");
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Enjoy Your Movies!");
                break;
            } else {
                System.out.println("Menu tidak valid. Silakan pilih menu yang tersedia.");
            }
        }

        input.close();
    }
}