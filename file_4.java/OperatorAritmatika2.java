
import java.io.*; //Digunakan agar program bisa memakai kelas untuk input/output

public class OperatorAritmatika2  { //Membuat sebuah clss bernama,nama file harus sama dengan nama class

    public static void main(String[] args) throws IOException { //dipakai karena bufferedreader bisa menghasilkan error
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); //Membuat objek input untuk membaca data dari keyboard

        System.out.print("Inputkan nilai a: "); //Menampilkan teks ke layar dan membaca nilai a
        int a = Integer.parseInt(input.readLine());

        System.out.print("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine()); //sama seperti sebelumnya tapi untuk nilai b

        System.out.print("inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine()); //sama tapi untuk nilai c

        int hasil = a + b + c;
        System.out.print("\nMaka Hasil Perhitungan = " + hasil);//menampilkan hasil perhitungan ke layar

    }  
}    

