import java.util.Scanner;
public class Kafe_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", 
        "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== DAFTAR MENU KAFE KAMPUS ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp" + harga[i]);
        }

        System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine(); // Membersihkan enter

        String[] daftarPesanan = new String[jumlahPesanan];
        int[] hargaPesanan = new int[jumlahPesanan];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            while (true) {
                System.out.print("Masukkan nama menu ke-" + (i + 1) + ": ");
                String cariMenu = input.nextLine();

                int indeks = -1;
                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(cariMenu)) {
                        indeks = j;
                        break;
                    }
                }

                if (indeks != -1) {
                    System.out.println(menu[indeks] + " tersedia (Rp" + harga[indeks] + ")");
                    daftarPesanan[i] = menu[indeks];
                    hargaPesanan[i] = harga[indeks];
                    totalBiaya += harga[indeks];
                    break;
                } else {
                    System.out.println("Menu tidak tersedia, silakan pilih menu lain.");
                }
            }
        }

        System.out.println("\n=== DAFTAR PESANAN ANDA ===");
        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println((i + 1) + ". " + daftarPesanan[i] + " - Rp" + hargaPesanan[i]);
        }
        System.out.println("---------------------------");
        System.out.println("Total Biaya: Rp" + totalBiaya);

        input.close();
    }
}
