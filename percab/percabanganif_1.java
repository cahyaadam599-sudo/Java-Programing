package percab;
import java.util.Scanner;
//untuk mengambil kelas scanner dari java.util
public class percabanganif_1 {
    // Deklarasi kelas percabanganIf_2
    public static void main(String[] args) {
        // kode utama yang akan dieksekusi saat program dijalankan
        Scanner input = new Scanner(System.in);
        //membuat objek scanner untuk mengambil input dari user
        int belanja;
        // bilangan bulat total belanja
        System.out.print("Inputkan total belanja anda: ");
        //meminta user untuk memasukkan sebuah total belanja dengan perintah system.out.println
        belanja = input.nextInt();
        //membaca input integer dari user
        if (belanja >= 700000) {
            // jika belanja kurang dari Rp 700000 maka jalankan kode dibawahnya
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
            // perintah untuk menampilkan pilihan teks selamat kepada user karena mendapat hadiah karena sudah belanja lebih dari Rp. 700000
         } else { 
            // blok kode ini akan di eksekusi
            int selisihbelanja = 700000 - belanja;
            // perintah untuk menampilkan pilihan lain jika total belanja kurang dari Rp. 700000
            System.out.println("Belanja anda kurang dari Rp. 500.000");
            // untuk memunculkan kalimat jika total belanja kurang dari Rp. 700000
            System.out.println("Silahkan tambah lagi belanjanya senilai RP. " + selisihbelanja);
            //meminta user untuk berbelanja lagi sampai total belanja lebih dari Rp. 700000
            System.out.println("Agar bisa mendapatkan bonus gantungan kuncui");
            //agar dapat bonus gantungan kunci harus lebih dari Rp. 700000
            
        }

    }
}
    

