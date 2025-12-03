import com.sun.tools.jconsole.JConsoleContext;

public class genapganji {
    public static void main(String[] args) {

        int number = 10;

        if (number % 2 == 0) {
            System.out.println(number + " is genap");
        } else {
            System.out.println(number + " is ganjil");
        }
        for (int i = 1; i <= 5; i++)
            if (i % 2 == 0) {
                System.out.println("angkanya adalah" + i + " is genap");
            } else {
                System.out.println("angkanya adalah" + i + " is ganjil");
            }


        for (int i = 10; i >= 5; i--)
            if (i % 2 == 0) {
                System.out.println("angkanya adalah" + i + " is genap");
            } else {
                System.out.println("angkanya adalah" + i + " is ganjil");
            }


        for (int i = 100; i >= 10; i = i - 31)
            if (i % 2 == 0) {
                System.out.println("angkanya adalah" + i + " is genap");
            } else {
                System.out.println("angkanya adalah" + i + " is ganjil");
            }

            int initialValue = 1;
            int loopStopValue = 6;
            String printStar = "*";
            String resultToPrint = "";
            int resultInt = 0;
            for (int y = initialValue; y <= loopStopValue; y++) {
                resultToPrint = resultToPrint + printStar;
                System.out.println(resultToPrint);
            }
        }
    }
