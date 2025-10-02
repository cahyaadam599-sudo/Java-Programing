import javax.swing.JOptionPane;

public class OperatorAssignmentLat2{
    public static void main(String[] args){
        int sirup = 5;
        int deterjen = 6;
        int mie = 10;

        sirup += Integer.parseInt(JOptionPane.showInputDialog("Bearapa jumlah sirup yang datang?)"));
        deterjen += Integer.parseInt(JOptionPane.showInputDialog("Bearapa jumlah deterjen yang datang?:"));
        mie += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah mie yang datang?"));

        System.out.println("Bertikut ini daftar stok barang yang ada di toko");
        System.out.println("Sirup: " + sirup + " Botol");
        System.out.println("Deterjen: " + deterjen + " bungkus");
        System.out.println("Mie instan: " + mie + " bungkus"); 
    }
}       

