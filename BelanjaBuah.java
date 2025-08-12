import java.util.Scanner;

public class BelanjaBuah {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        int Anggur = 5, Jeruk = 3;
        double hargaAnggur = 15000, hargaJeruk = 12000;
        double Total, bayar, kembalian;
        System.out.println("stock Anggur yang tersedia: " + Anggur);
        System.out.println("stock Jeruk yang tersedia: " + Jeruk);


        System.out.println("masukkan jumlah anggur yang dibeli:");
        String inputAnggur = input.next();
        System.out.println("masukkan jumlah jeruk yang dibeli:" );
        String inputJeruk = input.next();

        Total= (Anggur * hargaAnggur) + (Jeruk * hargaJeruk);
        System.out.println("Jumlah anggur yang dibeli" +Anggur+" dan Jeruk : " +Jeruk);
        System.out.println("Harga Anggur: Rp. " + hargaAnggur);
        System.out.println("Harga Jeruk: Rp. " + hargaJeruk);
        System.out.println("Total Harga: Rp. " + Total);
        System.out.println("===========================");
        System.out.println("Masukkan pembayaran ");
        bayar = input.nextDouble();
        kembalian = bayar - Total;
        System.out.println("Kembalian: " + kembalian);

        System.out.println("Terima kasih telah berbelanja di toko kami!");

        

       



    }
}