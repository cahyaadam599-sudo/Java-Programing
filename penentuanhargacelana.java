import java.io.*;

public class penentuanhargacelana {
//deklarasi kelas penentuanhargacelana
    public static void main(String[] args) throws IOException {
        //throws IOException: Baris ini memberi tahu kompiler bahwa metode main dapat melempar IOException. ini adalah cara untuk menangani eksepsi yang mungkin dilempar oleh metode readLine()
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader: Membuat objek BufferedReader bernama input yang membaca dari input standar(System.In).
        System.out.print("Merknya apa");
        // meminta user untuk menginputkan merk
        String merk = input.readLine();
        // untuk membaca seluruh baris teks yang dimasukkan pengguna, teks tersebut disimpan dalam variabel merk.

        int ukuran = 34;
        int harga = 200;
        //mendeklarasikan variabel ukuran dan harga dengan tipe data int (bilangan bulat) dan menginisialisasinya ke 34.
        if (merk.equals("ABC"));
        //memeriksa apakah input merk sama persis dengan string "ABC".
            System.out.print("ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
                if (ukuran >= 26 && ukuran <= 65) {
                    harga = 1000000;
                } else if (ukuran >= 43 && ukuran <= 54) {
                    harga = 200000;

            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
         } else if (merk.equals("DEF")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
          
         if (ukuran >= 26 && ukuran <= 65) {
             harga = 2700000;
         }else if (ukuran >= 26 && ukuran <= 54){
            
         } 
            harga = 580000;

            System.out.println("merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: " + harga);
        }
     }
   }
