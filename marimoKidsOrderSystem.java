import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class marimoKidsOrderSystem {
    public static void main(String[] args) throws IOException {
        
        String ms = "Manggo Sago";
        String cc = "Cheese Cuit";
        String as = " Alvocad Sago";

        int manggoSago = 13000;
        int cheeseCuit = 12000;
        int alvocadSago = 13000;

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Scanner scanner = new Scanner(System.in);


        System.out.println("**************************************************************************************");
        System.out.println("**                                                                                  **");
        System.out.println("**                               SELAMAT DATANG                                     **");
        System.out.println("**                                      DI                                          **");
        System.out.println("**                                 MARIMO KIDS                                      **");
        System.out.println("**                                                                                  **");
        System.out.println("**************************************************************************************");
        System.out.println("**                                                                                  **");
        System.out.println("**   MENU :                                      harga                              **");
        System.out.println("**   1.mangoSago                                 = 13000                            **");
        System.out.println("**   2.cheeseCuit                                = 12000                            **");
        System.out.println("**   3.alvocadSago                               = 13000                            **");
        System.out.println("**                                                                                  **");
        System.out.println("**************************************************************************************");
        String pesanan = "";
        int totalBayar = 0;
        int banyakPesanan = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
            pesanan = reader.readLine();
            System.out.print("masukan jumlah pesanan anda: ");
            banyakPesanan = Integer.parseInt(reader.readLine());
            if (pesanan.equals("1")) {
                totalBayar = totalBayar + manggoSago * banyakPesanan;
                System.out.println("pesanan anda adalah " + banyakPesanan + "X" + ms + " harga " + manggoSago + "total bayar saat ini : " + totalBayar);
            } else if (pesanan.equals("2")) {
                totalBayar = totalBayar + cheeseCuit * banyakPesanan;
                System.out.println("pesanan anda adalah " + banyakPesanan + "X" + cc + " harga " + cheeseCuit + "total bayar saat ini : " + totalBayar);
            } else if (pesanan.equals("3")) {
                totalBayar = totalBayar + alvocadSago * banyakPesanan;
                System.out.println("pesanan anda adalah " + banyakPesanan + "X" + as + " harga " + alvocadSago + "total bayar saat ini : " + totalBayar);
            } else {
                System.out.println(" Produk tidak dikenali ");
                continue;
            }
            if (i < 5) {
                System.out.print("apakah anda ingin memesan  lagi (y/n) :");
                String yOrN = reader.readLine();
                if (yOrN.equals("n")) {
                    break;
                }
            }
        }
        System.out.println("Total bayar anda  " + "=" + totalBayar);

    }
}