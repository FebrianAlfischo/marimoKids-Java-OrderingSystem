public class Main {
    public static void main(String[] args) {
        //  String namaAnda = "Alfis";

        int nilaiAgamaAnda = 90;
        int kehadiran = 79;
        //negasi NOT (!)
        // Or (||)
        // AND (&&)

        if (nilaiAgamaAnda != 90) {
            System.out.println("selamat anda lulus ujian agama nilai anda" + nilaiAgamaAnda);
        } else {
            System.out.println("maaf anda tidak lulus ujian agama nilai anda " + nilaiAgamaAnda);
        }


        if (nilaiAgamaAnda >= 90){
            System.out.println("selamat anda lulus ujian agama nilai anda" + nilaiAgamaAnda + "nilai kehadiran" + kehadiran);
        } else {
            System.out.println("maaf anda tidak lulus ujian agama nilai anda " + nilaiAgamaAnda + "nilai kehadiran" + kehadiran);
        }


        if (nilaiAgamaAnda >= 50 || kehadiran >= 60){
            System.out.println("selamat anda lulus ujian agama nilai anda" + nilaiAgamaAnda+ "nilai kehadiran" + kehadiran);
        } else {
            System.out.println("maaf anda tidak lulus ujian agama nilai anda " + nilaiAgamaAnda + "nilai kehadiran" + kehadiran);
        }
        if (nilaiAgamaAnda >= 76 && kehadiran >= 90){
            System.out.println("selamat anda lulus ujian agama nilai anda" + nilaiAgamaAnda +"nilai kehadiran" + kehadiran);
        } else {
            System.out.println("maaf anda tidak lulus ujian agama nilai anda " + nilaiAgamaAnda + "nilai kehadiran" + kehadiran);
        }

    }


    /*    if (namaAnda == "Alfis") {
            System.out.println(namaAnda == "Alfis");
            System.out.println("hallo Alfis, Selamat datang di program Java saya");
        } else {
            System.out.println("Anda bukan Alfis, anda tidak boleh masuk");
        }

    }
}


    /*int a = 10;
    int b = 20;
    Double c = (double) a / b;
    String d = "3100";
    int hasil1 = b;
    hasil1 = hasil1 + b;
    int hasil2 = hasil1 + a +b;
    int hasil3 = b + a + Integer.parseInt(d);
    System.out.println(hasil3);

    System.out.println(hasil1);

    System.out.println(hasil2);

    System.out.println(c);

    System.out.println(a * b);
    System.out.println(b /a);
    System.out.println(a +     b);
    System.out.println(a - b);

        System.out.printf("Hello and welcome!");

//warning ini jangan d hapus
    /*String mySecondClass = "in the day saya melanjutkan pembelajaran saya yang kedua tentang coding bersama Mr billy " + "monday";

    String mySecondClass1 = "in the day saya melanjutkan pembelajaran saya yang kedua tentang coding bersama Mr billy " + "monday";
/*untuk menggunakan nama variable tidak boleh sama
    String hasil = mySecondClass + mySecondClass1;

    System.out.println("saya bisa " + "pasti bisa " + mySecondClass);

    System.out.println(mySecondClass + " " + mySecondClass1);

    System.out.println(hasil);*/

    }

