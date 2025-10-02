import java.util.Scanner;
    public class operatorlogika_13{
        
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("Berikut ini manakah yang termasuk jenis operator di dalam pemrograman java?");
            System.out.println("A. operator Indosat");
            System.out.println("B. Operator Aritmatika");
            System.out.println("C. operator Telkomsel");
            System.out.println("D. operator Assigment");
            System.out.print("Jawaban anda");

            char jawaban = (input.next()).charAt(0);

             boolean cekjawaban = (jawaban == 'B') || (jawaban == 'D');
             System.out.println("Hasil jawaban: " + cekjawaban);


        }
    }

