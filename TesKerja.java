import java.util.Scanner;

public class TesKerja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==== Tes Seleksi Kerja PT Maju Jaya===");

        System.out.print("Masukkan nilai tes tulis(0 - 100): ");
        int tesTulis = input.nextInt();

        System.out.print("Masukkan nilai wawancara (0 - 100): ");
        int wawancara = input.nextInt();

        System.out.print("Masukkan nilai psikotes (0 - 100): ");
        int psikotes = input.nextInt();

        System.out.print("MAsukkan nilai tes Kesehatan(0 - 100): ");
        int kesehatan = input.nextInt();

        String hasil = (tesTulis >= 70 && wawancara >= 70 && psikotes >= 65 && kesehatan >= 60)
        ?"\nSELAMAT! anda LOLOS seleksi kerja."
        :"Maaf anda TIDAK LOLOS seleksi kerja.";

        System.out.println("\nHasil Seleksi: " + hasil); 

    }
}