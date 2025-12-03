import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class marimokids {
    public static void main(String[] args) throws IOException {
        int hasil = 0;
        int hasil1 = 0;
        int hasil2 = 0;
        int hasil3 = 0;
        int hasil4 = 0;
        int hasil5 = 0;
        String[] menu = {"manggo sago", "cheese cuit", "alvocad sago"};
        int[] harga = {13000, 13000, 13000};
        int menuLeght = menu.length;
        int hargaleght = harga.length;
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
        String pesanan ="";
        int totalBayar = 0;
        int banyakPesanan = 0;
        for (int i = 1; i <=5; i++ ){
            System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
            pesanan = reader.readLine();
            System.out.print("masukan jumlah pesanan anda: ");
            banyakPesanan = Integer.parseInt(reader.readLine());
            if (pesanan.equals("1")) {
            totalBayar = totalBayar + manggoSago * banyakPesanan;
            System.out.println("pesanan anda adalah " +banyakPesanan+"X"+ ms + " harga " + manggoSago + "total bayar saat ini : " + totalBayar  );
        } else if (pesanan.equals("2")) {
                totalBayar = totalBayar + cheeseCuit * banyakPesanan;
                System.out.println("pesanan anda adalah " +banyakPesanan+"X"+ cc + " harga " + cheeseCuit + "total bayar saat ini : " + totalBayar  );
        } else if (pesanan.equals("3")) {
                totalBayar = totalBayar + alvocadSago * banyakPesanan;
                System.out.println("pesanan anda adalah " +banyakPesanan+"X"+ as + " harga " + alvocadSago + "total bayar saat ini : " + totalBayar  );
        }else {
                System.out.println(" Produk tidak dikenali ");
                continue;
            }
            if (i < 5){
                System.out.print("apakah anda ingin memesan  lagi (y/n) :");
                String yOrN = reader.readLine();
                if (yOrN.equals("n")){
                    break;
                }
            }
        }
        System.out.println("Total bayar anda  " + "=" + totalBayar);


//        String pesananKeSatu = reader.readLine();
//        System.out.println("jawaban anda :" + pesananKeSatu);
//
//        System.out.print("masukan jumlah pesanan anda: ");
//        int juml1 = Integer.parseInt(reader.readLine());
//
//        if (pesananKeSatu.equals("1")) {
//            hasil1 = manggoSago * juml1;
//            System.out.println("pesanan anda adalah " + juml1 + "x" + ms + " harga:" + hasil1);
//        } else if (pesananKeSatu.equals("2")) {
//            hasil1 = cheeseCuit * juml1;
//            System.out.println("pesanan anda adalah " + juml1 + "x" + cc + " harga:" + hasil1);
//        } else if (pesananKeSatu.equals("3")) {
//            hasil1 = manggoSago * juml1;
//            System.out.println("pesanan anda adalah " + juml1 + "x" + as + " harga: " + hasil1);
//        }
//        System.out.print("apakah anda ingin memesan  lagi (y/n) :");
//        String yOrN = reader.readLine();
//        System.out.println("jawaban anda :" + yOrN);
//
//        if (yOrN.equals("n")) {
//            hasil=hasil+hasil1;
//            System.out.println("Total harga  " + "=" + hasil);
//        } else if (yOrN.equals("y")) {
//
//            System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
//            String pesananKe2 = reader.readLine();
//            System.out.println("jawaban anda :" + pesananKe2);
//
//            System.out.print("masukan jumlah pesanan anda: ");
//            int juml2 = Integer.parseInt(reader.readLine());
//
//            if (pesananKe2.equals("1")) {
//                hasil2 = manggoSago * juml2;
//                System.out.println("pesanan anda adalah " + juml2 + "x" + ms + " harga:" + hasil2);
//            } else if (pesananKe2.equals("2")) {
//                hasil2 = cheeseCuit * juml2;
//                System.out.println("pesanan anda adalah " + juml2 + "x" + cc + " harga:" + hasil2);
//            } else if (pesananKe2.equals("3")) {
//                hasil2 = manggoSago * juml2;
//                System.out.println("pesanan anda adalah " + juml2 + "x" + as + " harga: " + hasil2);
//            }
//            System.out.print("apakah anda ingin memesan  lagi (y/n) :");
//            String yOrN2 = reader.readLine();
//            System.out.println("jawaban anda :" + yOrN2);
//
//            if (yOrN2.equals("n")) {
//                hasil =hasil+ hasil1 + hasil2;
//                System.out.println("Total harga  " + "=" + hasil);
//            } else if (yOrN2.equals("y")) {
//
//                System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
//                String pesananKe3 = reader.readLine();
//                System.out.println("jawaban anda :" + pesananKe3);
//
//                System.out.print("masukan jumlah pesanan anda: ");
//                int juml3 = Integer.parseInt(reader.readLine());
//
//                if (pesananKe3.equals("1")) {
//                    hasil3 = manggoSago * juml3;
//                    System.out.println("pesanan anda adalah " + juml3 + "x" + ms + " harga:" + hasil3);
//                } else if (pesananKe3.equals("2")) {
//                    hasil3 = cheeseCuit * juml3;
//                    System.out.println("pesanan anda adalah " + juml3 + "x" + cc + " harga:" + hasil3);
//                } else if (pesananKe2.equals("3")) {
//                    hasil3 = manggoSago * juml3;
//                    System.out.println("pesanan anda adalah " + juml3 + "x" + as + " harga: " + hasil3);
//                }
//                System.out.print("apakah anda ingin memesan  lagi (y/n) :");
//                String yOrN3 = reader.readLine();
//                System.out.println("jawaban anda :" + yOrN3);
//
//                if (yOrN3.equals("n")) {
//                    hasil = hasil + hasil1+ hasil2 + hasil3;
//                    System.out.println("Total harga  " + "=" + hasil);
//                } else if (yOrN3.equals("y")) {
//
//                    System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
//                    String pesananKe4 = reader.readLine();
//                    System.out.println("jawaban anda :" + pesananKe4);
//
//                    System.out.print("masukan jumlah pesanan anda: ");
//                    int juml4 = Integer.parseInt(reader.readLine());
//
//                    if (pesananKe4.equals("1")) {
//                        hasil4 = manggoSago * juml4;
//                        System.out.println("pesanan anda adalah " + juml4 + "x" + ms + " harga:" + hasil4);
//                    } else if (pesananKe4.equals("2")) {
//                        hasil4 = cheeseCuit * juml4;
//                        System.out.println("pesanan anda adalah " + juml4 + "x" + cc + " harga:" + hasil4);
//                    } else if (pesananKe2.equals("3")) {
//                        hasil4 = manggoSago * juml4;
//                        System.out.println("pesanan anda adalah " + juml4 + "x" + as + " harga: " + hasil4);
//                    }
//                    System.out.print("apakah anda ingin memesan  lagi (y/n) :");
//                    String yOrN4 = reader.readLine();
//                    System.out.println("jawaban anda :" + yOrN4);
//
//                    if (yOrN4.equals("n")) {
//                        hasil = hasil + hasil1 + hasil2 + hasil3 + hasil4;
//                        System.out.println("Total harga  " + "=" + hasil);
//                    } else if (yOrN4.equals("y")) {
//
//                        System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
//                        String pesananKe5 = reader.readLine();
//                        System.out.println("jawaban anda :" + pesananKe5);
//
//                        System.out.print("masukan jumlah pesanan anda: ");
//                        int juml5 = Integer.parseInt(reader.readLine());
//
//                        if (pesananKe5.equals("1")) {
//                            hasil5 = manggoSago * juml5;
//                            System.out.println("pesanan anda adalah " + juml5 + "x" + ms + " harga:" + hasil5);
//                        } else if (pesananKe5.equals("2")) {
//                            hasil5 = cheeseCuit * juml5;
//                            System.out.println("pesanan anda adalah " + juml5 + "x" + cc + " harga:" + hasil5);
//                        } else if (pesananKe2.equals("3")) {
//                            hasil5 = manggoSago * juml5;
//                            System.out.println("pesanan anda adalah " + juml5 + "x" + as + " harga: " + hasil5);
//                        }
//                        System.out.print("apakah anda ingin memesan  lagi (y/n) :");
//                        String yOrN5 = reader.readLine();
//                        System.out.println("jawaban anda :" + yOrN5);
//
//                        if (yOrN5.equals("n")) {
//                            hasil = hasil + hasil1 + hasil2 + hasil3 + hasil4 +hasil5;
//                            System.out.println("Total harga  " + "=" + hasil);
//                        } else if (yOrN5.equals("y")) {
//                            hasil = hasil + hasil1 + hasil2 + hasil3 + hasil4 + hasil5;
//                            System.out.println("maaf untuk pemesanan hanya dapat dilakukan 5x pengulagan");
//                            System.out.println("Total harga  " + "=" + hasil);
                        }
                     /*   System.out.print("apakah anda ingin memesan  lagi (y/n) :");
                        String yOrN5 = reader.readLine();
                        System.out.println("jawaban anda :" + yOrN5);

                        if (yOrN5.equals("n")) {
                            hasil=hasil+hasil2+hasil3+hasil4+hasil5;
                            System.out.println("Total harga  " + "=" +hasil );
                        } else if (yOrN2.equals("y")) {
                        }
                }

        }



        }
        //   System.out.print("masukan nilai angka pertama: ");
        // int inputAngkaPertama = Integer.parseInt(reader.readLine());

        System.out.print("masukan operator1: ");
        String operator1 = reader.readLine();
        System.out.println("operator yang anda masukan" + operator1);

        System.out.print("masukan angka KeDua: ");
        int inputAngkaKeDua = Integer.parseInt(reader.readLine());

      if (operator1.equals("+")) {
            hasil = inputAngkaPertama + inputAngkaKeDua;
        } else if (operator1.equals("-")) {
            hasil = inputAngkaPertama - inputAngkaKeDua;
        } else if (operator1.equals("*")) {
            hasil = inputAngkaPertama * inputAngkaKeDua;
        }


    }




        int pesananPertama = Integer.parseInt(reader.readLine());




        System.out.print("apakah anda ingin memesan  lagi (y/n) :");
        String yOrN = reader.readLine();
        System.out.println("jawaban anda :" + yOrN);

        if (yOrN.equals("n")) {
            System.out.println("hasil dari : " + pesananPertama+ "=" + hasil);
        } else if (yOrN.equals("y")) {

        System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: ");
        int inputPesananKedua = Integer.parseInt(reader.readLine());

      */

                    }
//                }
//            }
//        }
//    }
//}