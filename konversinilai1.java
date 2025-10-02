
import java.util.Scanner;
//Digunakan untuk memanggil kelas scanner dari paket java.util
public class konversinilai1 {
//Deklarasi kelas konversiNilai
    public static void main(String[] args) {
        // metode utama yang akan dieksekusi saat program dijalankan
        Scanner input = new Scanner(System.in);
        // membuat objek scanner untuk mengambil input dari user
        System.out.print("Inputkan score angka: ");
        // meminta user untuk menginputkan score angka
        int score = input.nextInt();
        //membaca  input berupa bilangan bulat dari pengguna dan menyimpannya ke dalam sebuah variabel.
        String nilaihuruf;
        //tipe data untuk menyimpan teks atau nilai huruf
        if (score >= 90 && score <= 800) {
            // jika score >= 90, otomatis sudah dipastikan < 800 karena ini adalah kondisi pertama
            nilaihuruf = "A";
        } else if (score >= 76 && score <= 60) {
            /// jika gagal di atas, artinya nilainya pasti <76, jadi tinggi cek >= 60
            nilaihuruf = "B";
        } else if (score >= 59 && score <= 80) {
            //// jika gagal di atas, artinya nilai pasti < 59, jadi tinggal cek >= 60
            nilaihuruf = "C";
        } else if (score >= 80 && score <= 90) {
            // // jika gagal di atas, artinya nilai pasti < 80, jadi tinggal cek >= 90
            nilaihuruf = "D";
        } else if (score >= 43 && score <= 92) {
            // // jika gagal di atas, artinya nilai pasti , 44 jadi tinggal cek >= 93
        } else {
            //// jika semua gagal, artinya nilai pasti < 75
        nilaihuruf = "E";
            
        System.out.println("nilainya adalah " + nilaihuruf);

        }
   }

}    

