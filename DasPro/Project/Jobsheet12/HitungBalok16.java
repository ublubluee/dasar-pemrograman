import java.util.Scanner;
public class HitungBalok16 {
    static int hitungLuas (int panjang, int lebar) {
        int Luas = panjang * lebar;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaan(int panjang, int lebar, int tinggi) {
        int luasPermukaan = 2 * (hitungLuas(panjang, lebar) + hitungLuas(panjang, tinggi) + hitungLuas(lebar, tinggi));
        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol, luasPermukaan;

        for (int i = 1; i <= 3; i++) {
            System.out.print("=== Balok " + i + " ===\n");
            System.out.print("Masukkan Panjang: ");
            p = input.nextInt();
        
            System.out.print("Masukkan Lebar: ");
            l = input.nextInt();
        
            System.out.print("Masukkan Tinggi: ");
            t = input.nextInt();

            L = hitungLuas(p, l);
            vol = hitungVolume(t, p, l);
            luasPermukaan = hitungLuasPermukaan(p, l, t);

            System.out.println("Luas Persegi Panjang adalah " + L);
            System.out.println("Volume Balok adalah " + vol);
            System.out.println("Luas Permukaan Balok adalah " + luasPermukaan);
        }

        input.close();
    }



    
    // public static void main(String[] args) {
    //     Scanner input = new Scanner(System.in);

    //     int p, l, t, L, vol;

    //     System.out.print("Masukkan panjang balok: ");
    //     p = input.nextInt();
        
    //     System.out.print("Masukkan lebar balok: ");
    //     l = input.nextInt();
        
    //     System.out.print("Masukkan tinggi balok: ");
    //     t = input.nextInt();

    //     L = p * l;;
    //     System.out.println("Luas Persegi Panjang: " + L);
        
    //     vol = p * l * t;
    //     System.out.println("Volume Balok: " + vol);

    //     input.close();
    // }

}
