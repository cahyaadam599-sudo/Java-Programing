package tugas1;
import java.util.Scanner;


public class perulangan_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu = 0;
        do {
            System.out.println("--------------");
            System.out.println("Menu:\n1. Pnejumlahan\n2. penguarangan\n3. keluar");
            System.out.println("Masukkan menu pilihan anda: ");
            menu = input.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Anda memilih menu PENJUMLAHAN");
                    break;
                case 2:
                    System.out.println("Anda memilih menu PENGURANGAN");
                    break;
                case 3:
                    System.out.println("PRogram berhenti!");
                    break;
                System.out.println("\n");
                while (menu != 3);

            }
        }
    }
}