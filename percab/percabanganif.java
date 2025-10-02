
import java.util.Scanner;
// Digunakan untuk memanggil kelas scanner dari paket java.util
public class percabanganif{
//Deklarasi kelas percabanganIf
    public static void main(String[] args) {
        //kode utama yang akan dieksekusi saat program dijalankan
        Scanner input = new Scanner(System.in);
        //membuat objek scanner untuk mengambil input dari user
        int belanja;
        //Bilangan bulat total belanja

        System.out.print("Inputkan Total belanja anda: ");
        // meminta user untuk memasukkan sebuah total belanja dengan perintah system.out.println
        belanja = input.nextInt();
        //percabangan if akan mengecek apakah total belanja yang akan dimasukkan lebih dari Rp. 60000
        if (belanja >= 60000) {
            // memberikan perintah bahwa minimal belanja lebih dari Rp. 60000
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
            // jika lebih dari Rp. 60000 maka munculkan kata selamat anda mendapatkan hadiah gantungan kunci akan keluar
        }
    }
}