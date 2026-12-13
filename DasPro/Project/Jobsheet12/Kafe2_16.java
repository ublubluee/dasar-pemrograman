//import java.util.Scanner;
public class Kafe2_16 {
    // public static void menu(String namaPelanggan, boolean isMember, int jamKunjung) {
    //     System.out.println("Selamat datang, " + namaPelanggan + "!");
        
    //     if (isMember) {
    //         System.out.println("Anda adalah member. Dapatkan diskon 10% untuk setiap pembelian!");
    //     }

    //     if (jamKunjung >= 14 && jamKunjung <= 16) {
    //         System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
    //     }

    //     System.out.println("====== MENU RESTO KAFE ======");
    //     System.out.println("1. Kopi Hitam - Rp 15.000");
    //     System.out.println("2. Cappuccino - Rp 20.000");
    //     System.out.println("3. Latte - Rp 22.000");
    //     System.out.println("4. Teh Tarik - Rp 12.000");
    //     System.out.println("5. Roti Bakar - Rp 10.000");
    //     System.out.println("6. Mie Goreng - Rp 18.000");
    //     System.out.println("Silakan pilih menu yang Anda inginkan.");
    // }
    
    // public static void main(String[] args) {
    //     Scanner input = new Scanner(System.in);

    //     System.out.print("Masukkan Nama Pelanggan: ");
    //     String nama = input.nextLine();

    //     System.out.print("Apakah Anda Member? (y/n): ");
    //     String statusInput = input.nextLine();
    //     boolean isMember = statusInput.equalsIgnoreCase("y");

    //     System.out.print("Masukkan Jam Kunjung (8-22): ");
    //     int jamKunjung = input.nextInt();

    //     menu(nama, isMember, jamKunjung);

    //     input.close();
    // }
    
    public static void ubahNama(String nama) {
        nama = "Tamu";
        System.out.println("Di dalam fungsi: " + nama);
    }

    public static void main(String[] args) {
        String nama = "Andi";
        ubahNama(nama);
        System.out.println("Di main: " + nama);
    }
}
