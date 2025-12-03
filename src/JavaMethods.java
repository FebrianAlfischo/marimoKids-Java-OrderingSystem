import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public class JavaMethods {
    public static void main(String[] args) {
        product product = new product("puding Kocok",14000);

            product product1 = new product("Mango Sago", 15000);
            product product2 = new product("chese cuit", 13000);
            System.out.println(product1);
            System.out.println(product2);



            product1.nama = "manggo sago deluxe";
            product1.harga = -15000;
            System.out.println(product1);

            ProductWithEncapsulation product3 = new ProductWithEncapsulation();
            product3.setNama("avocado Juice");
            product3.setHarga(-25000);

            System.out.println(product3.getNama());
            System.out.println("Harga :" +product3.getHarga());

        DecimalFormat kursIndonesia = (DecimalFormat) DecimalFormat.getCurrencyInstance();
        DecimalFormatSymbols formatRp = new DecimalFormatSymbols();

        formatRp.setCurrencySymbol("Rp. ");
        formatRp.setMonetaryDecimalSeparator(',');
        formatRp.setGroupingSeparator('.');

        kursIndonesia.setDecimalFormatSymbols(formatRp);
        System.out.printf("Harga: %s %n", kursIndonesia.format(product.harga));


        NumberFormat kurensiIndonesia = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        System.out.printf("Harga : %s %n", kurensiIndonesia.format(product1.harga));
        System.out.printf("Harga : %s %n", kurensiIndonesia.format(product2.harga));
        System.out.printf("Harga : %s %n", kurensiIndonesia.format(product3.getHarga()));


    }



     /*
     product product1 = new product();

     product1.name = "manggo sago deluxe";
     product1.price = -15000;
     System.out.println(product1);

     ProductWithEncapsulation product2 = new ProductWithEncapsulation();
     product2.setName("avocado Juice");
     product2.setPrice(25000);
     System.out.println(product2.getName());
     System.out.println(product2.getName());




    }
}




 /*   static void greet (){
        System.out.println("Hello Worid");
        System.out.println("Hello World kedua");

    }
    void getGreeting (){
        System.out.println("Hello From getGreeting Methods");
    }
    void printMessage(String message){
        System.out.println("message: " + message);

    }

    void getIntegerValue( Integer valueInt){
        System.out.println("nilai Yang diterima :"+ valueInt);
        Integer hasil = valueInt + 10;
        System.out.println("hasil tambah 10 :" + hasil);

    }

 String getMessage () {
     String returnedMessage = "this is returned Message";
     return returnedMessage;
 }
  Integer addNumbers (Integer a, Integer b) {
      return a + b;
 }

 boolean isPositive ( Integer numbers){
        return numbers > 0;
 }

   public static void main (String[] args){
        Car myCar = new Car();
        myCar.brand ="ferarri";
        myCar.year = 2025;

       System.out.println(myCar.brand);
       System.out.println(myCar.year);
       myCar.kalakson();


       String greetingResult = myCar.greatingName("Willy");
       System.out.println(greetingResult);

        greet();
        JavaMethods jm = new JavaMethods();
        jm.getGreeting();

        jm.printMessage("this is text message");
        String messageYangAkanDiPrit = "this is text message yang lebih panjang";
       System.out.println(messageYangAkanDiPrit);

       Integer nilaiAwal =78;
       jm.getIntegerValue(nilaiAwal);

        String resultFromMethods = jm.getMessage();
        resultFromMethods += "-ini thext tambahan sesuai dengan Permintaan client kita";

       System.out.println(resultFromMethods);

       Integer resultInt = jm.addNumbers( 7,9);
       System.out.println("hasil penjumlahan " + (nilaiAwal + resultInt));

       boolean checkIsPositive = jm.isPositive(+ 2);
       System.out.println("is returned positive" +  checkIsPositive);

   }
    }



*/
    }
