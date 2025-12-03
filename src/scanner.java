import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class scanner {
    public static void main(String[] args) throws IOException{

        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan angka pertama :");
        int angkaPertama = scanner.nextInt();
        System.out.println("angka Pertama adalah "+ angkaPertama );
        scanner.nextLine();

        System.out.print("Masukan operator: ");
        String operator = scanner.nextLine();
        System.out.println ("operatornya adalah " + operator );

     //   System.out.print("Masukan operator :");3
       // int operator = scanner.nextInt();
        //System.out.println("operatornya adalah " + operator);

        System.out.print("Masukan Angka ketiga :");
        int angkaKeTiga = scanner.nextInt();
        System.out.println("angka ketiga yang anda masukan : "+angkaKeTiga);

  //      int hasil= angkaPertama + angkaKeTiga;
    //            hasil = angkaPertama+angkaKeTiga;
                System.out.println( "hasil dari "+angkaPertama + operator+ angkaKeTiga+"=");

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("masukan nilai angka pertama: ");
        int inputAngka1 = Integer.parseInt(reader.readLine());

        System.out.print("masukan operator: ");
        String operator1 = reader.readLine();
        System.out.println("operator yang anda masukan" + operator1);

        System.out.print("masukan angka Kedua: ");
        int inputAngkaKedua = Integer.parseInt(reader.readLine());
        System.out.println("hasil dari" + inputAngka1 + operator1 + inputAngkaKedua + "=" );




      /*  System.out.print("Masukan nilai agama " + inputStr +":");
        int angkaKedua = scanner.nextInt();
        System.out.println("nilai Agama adalah "+ nilaiAgama);


        System.out.print("Masukan Nama Mahasiswa : ");
        String inputStr = scanner.nextLine();
        System.out.println("Nama Mahasiswa yang anda masukan adalah "+ inputStr);

        System.out.print("Masukan nilai agama " + inputStr +":");
        int nilaiAgama = scanner.nextInt();
        System.out.println("nilai Agama adalah "+ nilaiAgama);

        System.out.print("Masukan nilai kehadiran "+ inputStr+" :");
        int kehadiran = scanner.nextInt();
        System.out.println("nilai kehadiran adalah :" + kehadiran);

        System.out.print("masukan Hasil UJian "+ inputStr + ":"  );
        boolean kehadiranBesarDari50 = kehadiran >=50;
        boolean kehadiranKecilDari50 = kehadiran <=50;
        if (nilaiAgama >=75 && kehadiranBesarDari50) {
            System.out.println("nilai A");
        } else if (nilaiAgama <=50 && kehadiranBesarDari50) {
            System.out.println("nilai C");
        } else if (nilaiAgama <75 && kehadiranBesarDari50) {
            System.out.println("nilai B");
        } else if (kehadiranKecilDari50) {
            System.out.println("nilai E");}

        int nilaiAgamaAnda = scanner.nextInt();
        /*
        boolean hasilujian = scanner.nextBoolean();
        System.out.println( "hasil ujian adalah" + hasilujian);


      /*  Scanner hasilUjian = new Scanner();

        while (scanner.hasNext(inputInt >=75 ) && !scanner.hasNextBoolean(kehadiran>=50)) {
            scanner.next();
        }

        if (scanner.hasNextBoolean(inputInt >=75 && kehadiran>=50)) {
            System.out.print("nilai A ");
            System.out.println(hasilUjian.nextBoolean());
        } else if {
            System.out.println("No boolean found");
                boolean kehadiranBesarDari50 = kehadiran >=50;
        System.out.println(boolean kehadiranBesarDari50 = kehadiran >=50;
        System.out.println("hasil ujian adalah" +
        if (inputInt >=75 && kehadiranBesarDari50) {
            System.out.println("nilai A");
        } else if (inputInt <=50 && kehadiranBesarDari50) {
            System.out.println("nilai C");
        } else if (inputInt <=75 && kehadiranBesarDari50) {
            System.out.println("nilai B");
        } else if (kehadiranKecilDari50) {
            System.out.println("nilai E");}
 );
        boolean kehadiranBesarDari50 = kehadiran >=50;
        boolean kehadiranKecilDari50 = kehadiran <=50;


        if (inputInt >=75 && kehadiranBesarDari50) {
            System.out.println("nilai A");
        } else if (inputInt <=50 && kehadiranBesarDari50) {
            System.out.println("nilai C");
        } else if (inputInt <=75 && kehadiranBesarDari50) {
            System.out.println("nilai B");
        } else if (kehadiranKecilDari50) {
            System.out.println("nilai E");}

       */

        }


}


