import java.util.Scanner;
class operatorternarylat_16{
    
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.println("Jawab pertanyaan dengan masukkan (ya) atau (tidak)");
        System.out.println("Apakah nilai akademik kamu lebih dari 70?");
        String a = input.next();
        System.out.println("Apakah tidakhadirnya kamu selama 1 semester kurang dari 10?");
        String b = input.next();
        

        String hasil;

        // contoh operator ternary
        hasil = a.equals("ya")  && b.equals("ya") ? "Selamat kamu naik kelas... :)" : "Semangat belajar lagi";
        System.out.println(hasil);

        hasil = a.equals("tidak") && b.equals("tidak") ? "Maaf, kamu tidak naik kelas" : "pertahankan nilaimu";
        System.out.println(hasil);
    }
}