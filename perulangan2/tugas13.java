package perulangan2;
import java.util.Scanner;



public class tugas13 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = n; n >= 1; i--) {
            for (int j = 1; j <= n; j++) {

                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
    

