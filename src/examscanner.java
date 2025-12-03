import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class examscanner {
    public static void main(String[] args) throws IOException {
        int hasil = 0;
        int hasil1 = 0;
        String input = "";

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Scanner scanner = new Scanner(System.in);

        System.out.print("masukan nilai angka pertama: ");
        int inputAngkaPertama = Integer.parseInt(reader.readLine());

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
        System.out.print("apakah anda ingin menghitung lagi (y/n) :");
        String yOrN = reader.readLine();
        System.out.println("jawaban anda :" + yOrN);

        if (yOrN.equals("n")) {
            System.out.println("hasil dari : " + inputAngkaPertama + operator1 + inputAngkaKeDua + "=" + hasil);
        } else if (yOrN.equals("y")) {

            System.out.print("masukan operator2: ");
            String operator2 = reader.readLine();
            System.out.println("operator yang anda masukan" + operator2);

            System.out.print("masukan angka KeTiga: ");
            int inputAngkaKeTiga = Integer.parseInt(reader.readLine());
            if (operator2.equals("+")) {
                hasil = hasil + inputAngkaKeTiga;
            } else if (operator2.equals("-")) {
                hasil = hasil - inputAngkaKeTiga;
            } else if (operator2.equals("*")) {
                hasil = hasil * inputAngkaKeTiga;
            }

            System.out.print("apakah anda ingin menghitung lagi (y/n) :");
            String yOrN1 = reader.readLine();
            if (yOrN1.equals("n")) {
                System.out.println("hasil dari : " + inputAngkaPertama + operator1 + inputAngkaKeDua + operator2 + inputAngkaKeTiga + "=" + hasil);
            } else if (yOrN1.equals("y")) {

                System.out.print("masukan operator3: ");
                String operator3 = reader.readLine();
                System.out.println("operator yang anda masukan" + operator3);

                System.out.print("masukan angka KeEmpat: ");
                int inputAngkaKeEmpat = Integer.parseInt(reader.readLine());
                if (operator3.equals("+")) {
                    hasil = hasil + inputAngkaKeEmpat;
                } else if (operator3.equals("-")) {
                    hasil = hasil - inputAngkaKeEmpat;
                } else if (operator3.equals("*")) {
                    hasil = hasil * inputAngkaKeEmpat;
                }

                System.out.println("hasilnya adalah " + inputAngkaPertama + operator1 + inputAngkaKeDua + operator2 + inputAngkaKeTiga + operator3 + inputAngkaKeEmpat + "=" + hasil);

            }
     /*       String MS = "mangoSago";
            String CC = "cheeseCuit";
            String AS = "alvocadSago";
            int manggoSago = 13000;
            int cheeseCuit = 13000;
            int alvocadSago = 13000;

            System.out.println("**************************************************************************************");
            System.out.println("**                                                                                  **");
            System.out.println("**                               SELAMAT DATANG                                     **");
            System.out.println("**                                      DI                                          **");
            System.out.println("**                                 MARIMO KIDS                                      **");
            System.out.println("**                                                                                  **");
            System.out.println("**************************************************************************************");
            System.out.println("**                                                                                  **");
            System.out.println("**   MENU :                                                                         **");
            System.out.println("**   1.mangoSago = 13000                                                            **");
            System.out.println("**   2.cheeseCuit = 13000                                                           **");
            System.out.println("**   3.alvocadSago = 13000                                                          **");
            System.out.println("**                                                                                  **");
            System.out.println("**************************************************************************************");


            System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: " );
            int inputPesananPertama= Integer.parseInt(reader.readLine());
            System.out.println(hasil1);

            System.out.print("SILAHKAN PILIH MENU ANDA  + TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU: " );
            int inputPesananKedua = Integer.parseInt(reader.readLine());

            if ()



          if (inputPesananPertama.
                hasil1 = manggoSago;
                System.out.println("Pesanan Anda : " + MS + "  " + "harga " + hasil1);
            } else if (pesananPertama.equals(2)) {
                hasil1 = cheeseCuit;
                System.out.println("Pesanan Anda : " + CC + "  " + "harga " + hasil1);
            } else if (pesananPertama.equals(2)) {
                hasil1 = alvocadSago;
                System.out.println("Pesanan Anda : " + AS + "  " + "harga " + hasil1);
            }

            System.out.print("apakah adalagi yang anda pesan (y/n) :");
            String yesOrNo = reader.readLine();
            System.out.println("jawaban anda :" + yesOrNo);

            if (yesOrNo.equals("n")) {
                System.out.println("Pesanan Anda: " + pesananPertama+ "  " +"Total Harga+ "+"="+hasil1);;
            } else if (yesOrNo.equals("y")) {
                System.out.print("SILAHKAN PILIH MENU ANDA " + "TEKAN (1/2/3) SESUAI YANG TERTERA PADA MENU");
                int pesananKe2 = reader.readLine();
                if (pesananKe2.equals(1)) {
                    hasil1 = manggoSago;
                    System.out.println("Pesanan Anda : " + MS + "  " + "harga " + hasil1);
                } else if (pesananPertama.equals(2)) {
                    hasil1 = cheeseCuit;
                    System.out.println("Pesanan Anda : " + CC + "  " + "harga " + hasil1);
                } else if (pesananPertama.equals(2)) {
                    hasil1 = alvocadSago;
                    System.out.println("Pesanan Anda : " + AS + "  " + "harga " + hasil1);
                }

                System.out.print("apakah adalagi yang anda pesan (y/n) :");
                String yesOrNo2 = reader.readLine();
                System.out.println("jawaban anda :" + yesOrNo2);

                if (yesOrNo.equals("n")) {
                   hasil1=hasil1+pesananKe2
                    System.out.println("Pesanan Anda: " + pesananPertama+ "  " +"Total Harga+ "=" + hasil1);
                } else if (yesOrNo.equals("y")) {


            }
        }
       /*         System.out.println("hasilnya anda :" + yOrN1);

                System.out.print("masukan operator3: ");
                String operator3 = reader.readLine();
                System.out.println("operator yang anda masukan" + operator3);

                System.out.print("masukan angka KeEmpat: ");
                int inputAngkaKeEmpat = Integer.parseInt(reader.readLine());


                int[] myNumbers = {inputAngkaPertama, inputAngkaKeDua, inputAngkaKeTiga, inputAngkaKeEmpat};
                int hasilnyaAdalah = 0;
            }
        }
    }


       /* for (int i = 0; i < myNumbers.length; i++) {
            hasilnyaAdalah += myNumbers[i];
        }
        if (operator3)
        System.out.println("hasil dari" + inputAngkaPertama + operator1 + inputAngkaKeDua + operator2 + inputAngkaKeTiga + operator3 + inputAngkaKeEmpat + " :" + hasilnyaAdalah);

        //  hasil = hasil+ inputAngkaPertama + operator1 + inputAngkaKeDua + operator2 + inputAngkaKeTiga + operator3 + inputAngkaKeEmpat;
        ;
    }

    }*/






       /* System.out.print("Masukan angka pertama :");
        int angkaPertama = scanner.nextInt();
        System.out.println("angka Pertama adalah " + angkaPertama);
        scanner.nextLine();
        System.out.print("Masukan operator: ");
        String operator1 = scanner.nextLine();
        System.out.println("operatornya adalah " + operator1);
        scanner.nextInt();
        System.out.print("Masukan Angka kedua :");
        int angkaKeDua = scanner.nextInt();
        System.out.println("angka ketiga yang anda masukan : " + angkaKeDua);
        scanner.nextLine();
        System.out.print("Masukan operator: ");
        String operator2 = scanner.nextLine();
        System.out.println("operatornya adalah " + operator2);
        scanner.nextInt();

        System.out.print("Masukan Angka ketiga :");
        int angkaKeTiga = scanner.nextInt();
        System.out.println("angka ketiga yang anda masukan : " + angkaKeTiga);
        scanner.nextLine();

        System.out.print("Masukan operator: ");
        String operator3 = scanner.nextLine();
        System.out.println("operatornya adalah " + operator3);
        scanner.nextInt();

        System.out.print("Masukan Angka ketiga :");
        int angkaKeEmpat = scanner.nextInt();
        System.out.println("angka ketiga yang anda masukan : " + angkaKeEmpat);

        input= (angkaPertama +" "+ operator1+ " "+angkaKeDua+" "+operator2+" "+angkaKeTiga+" "+operator3+""+angkaKeEmpat+" :");
    }
}*/

        }
    }
}