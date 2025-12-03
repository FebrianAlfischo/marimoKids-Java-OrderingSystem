import java.io.IOException;

public class sum {
    public static void main(String[] args) throws IOException {
        int[] myNumbers = {10, 20, 30, 40};
        int sumnyaAdalah = 0;
        int hasil=0;

// Loop through the array and add each element to sum
        String hasiljumlah= "hasil penjumlahan dari ";
        for (int i = 0; i < myNumbers.length; i++) {
            sumnyaAdalah += myNumbers[i];
            hasil = hasil + myNumbers[i];
            hasiljumlah = hasil + " " + myNumbers[i];
        }
            System.out.println(myNumbers);
            System.out.println(hasil);
            System.out.println(hasiljumlah);
            System.out.println("The sum is: " + sumnyaAdalah);
//pengunaan letak kurung kurawal berpengaruh pada hasil nya
        }
    }
