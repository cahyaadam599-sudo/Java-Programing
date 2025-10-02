package tugas1;
import java.util.Scanner;
//digunakan untuk mengimpor kelas scanner dari paket java.util

public class perulangan_10 {
// mendefinnisikan kelas publik bernama tugas_10
    public static void main(String[] args) {
        // metode utama yang akan di eksekusi saat program dijalankan
        Scanner input = new Scanner(System.in);
        //membuat objek scanner untuk membaca input dari pengguna
        String jawabanUser = "";
        //mendeklerasikan data tipe string bernama jawaban user dan emnginisialisai dengan string kosong
        while (jawabanUser.equalsIgnoreCase("ya")) {
            // perulangan  while yang akan terus berjalan selama jawaban user tidak sama dengan "ya"
            System.out.print("Apakah anda yakin ingin keluar? Jawab (ya/tidak): ");
            // meminta user menginput jawaban apakah ingin keluar atau tidak
            jawabanUser = input.nextLine();
            // menyimpan input dari user ke dalam variabel jawaban user

        }
    }
}
    

