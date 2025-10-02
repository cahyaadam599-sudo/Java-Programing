import java.util.Scanner;

 public class KonversiBulanke {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan angka hari");
        int angkahari = input.nextInt();

        switch (angkahari) {
            case 1:
                System.out.println("Hari Minggu");
                break;
            case 2:
                System.err.println("Hari senin");
                break;
            case 3:
                System.out.println("Hari Selasa");
                break;
            case 4:
                System.err.println("Hari Rabu");
                break;
            case 5:
                System.err.println("Hari khamis");
                break;
            case 6:
                System.err.println("Hari Jum\'at");
                break;
            case 7:
                System.out.println("Hari Sabtu");
                break;
            default:
                System.out.println("Angka yang anda inputkan tidak tersedia");
                

        }       

    }
 }