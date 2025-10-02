package file_4.java;

import java.awt.im.InputContext;

public class tugas_3 {
    public static void main(String[] args) {
        Console input = System.console();

        System.out.print("inputkan jenis kelamin: ");
        String jeniskelamin = input.readLine();

        System.out.print("Inputkan nomor sepatu: ");
        int nosepatu = Integer.parsenlnt(input.readLine());

        System.out.print("inputkan apakah sudah menikah?: ");
        boolean sudahmenikah = Boolean.parselnt(input.readLine());

        // menampilkan output
        System.out.println("\n====== Output  ======");
        System.out.println("Jenis Kelamin: " + jeniskelamin);
        System.out.println("Nomor Sepatu: " + nosepatu);
        System.out.println("Sudah Mneikah?: " + sudahmenikah);

    }   
        
}
