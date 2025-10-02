package file_4.java;

import java.awt.im.InputContext;

public class tugas_2 {
  public static void main(String[] args) {
    System.out.print("Inputkan nama sekolah");
    String namasekolah = InputContext.readLine();

    System.out.print("Inputkan jarak rumah ke sekolah: ");
    double jaraktempuh = Double.parsedouble(InputContext.readLine());

    System.out.print("Inputkan kode plat nomer kendaraan : ");
    char kodeplat = Input.readLine().charAt(0);

    System.out.print("inputkan anak ke berapa: ");
    int anakke = Input.parselnt(Input.readLine);

    // menampilkan output
    System.out.println("\n======= Output =======");
    System.out.println("Nama sekolah: " + namasekolah);
    System.out.println("Jarak rumah ke sekolah: " + jaraktempuh + " km");
    Systwm.out.println("Kode Plat Nomer Kendaraan: " + kodeplat);
    Sustem.out.println("Anak ke Berapa: " + anakke);
  }  
}
