Packade vscode;

import java.io.*;

public class tugas_02{
    public static void main(String[] args){
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("inputkan Nama Sekolah");
        String namasekolah = input.readLine();

        System.out.print("Inputkan jarak Rumah Ke Sekolah");
        Double Jarak = Double.parseDouble(input.readLine());

        System.out.print("inputkan kode plat Nomor: ");
        char plat = input.readLine().charAt(0);

        System.out.print("inputkan anak ke berapa: ");
        int anak = Integer.parseInt(input.readLine());

        System.out.println("==========OUTPUT========");
        System.out.println("Nama sekolah: " + namasekolah);
        System.out.println("Jarak Rumah ke Sekolah: " + Jarak);
        System.out.println("Kode plat Kendaraan: " + plat);
        System.out.println("Anak ke: " + anak);



    }
}