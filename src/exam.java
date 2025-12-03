public class exam {
    public static void main(String[] args) {
        String pr = "nilai ujian Agama mahasiswa dan tingkat kehadirannya";
        String pr1 = "nilai ujian agama mahasiswa";

        System.out.println("untuk mengetahui " + pr + " maka dilakukan ujian agama " + "diketahui " + pr1 + " sebagai berikut");

        String hasil = pr + " " +
                pr1 + " yaitu";

        System.out.println(hasil);

        int nilaiUJianAlfis = 76;
        int kehadiranAlfis = 50;

        boolean apaNilaiUjianAgamaAlfisLulus = nilaiUJianAlfis <=50 && kehadiranAlfis >=50;
        boolean apaNilaiUjianAgamaAlfisLulus1 = kehadiranAlfis!=50;

        int nilaiUjianYogi = 80;
        int kehadiranYogi = 45;

        int nilaiUjianMezi = 75;
        int kehadiranMezi = 80;

        String jumlahMahasiswa = "3";

        Double rataRataNilaiUjianAgama = (double) (nilaiUJianAlfis + nilaiUjianYogi + nilaiUjianMezi) / Integer.parseInt(jumlahMahasiswa);

        System.out.println(rataRataNilaiUjianAgama);

       if (apaNilaiUjianAgamaAlfisLulus){
           System.out.println("A."+" selamat anda lulus ujian agama dengan nilai " + nilaiUJianAlfis + " kategori nilai (C)" + " dengan kehadiran alfis  " + kehadiranAlfis +"%");
       } else if
        (nilaiUJianAlfis <= 75 && kehadiranAlfis >= 50) {
            System.out.println("B. " + "selamat anda lulus ujian agama dengan nilai " + nilaiUJianAlfis + " kategori nilai B" + " dengan kehadiran alfis  " + kehadiranAlfis +"%");

        } else if (nilaiUJianAlfis == 50 && kehadiranAlfis >= 50) {
            System.out.println("C. "+"selamat anda lulus ujian agama dengan nilai " + nilaiUJianAlfis + " kategori nilai C" + " dengan kehadiran alfis  " + kehadiranAlfis +"%");

        }else if (nilaiUJianAlfis >= 75 && kehadiranAlfis >= 50) {
            System.out.println("D. "+"selamat anda lulus ujian agama dengan nilai " + nilaiUJianAlfis + " kategori nilai (A)" + " dengan kehadiran alfis  " + kehadiranAlfis +"%");

        } else if (apaNilaiUjianAgamaAlfisLulus1){
            System.out.println("E."+"maaf anda belum lulus ujian agama dengan nilai E");
        }


        if (nilaiUjianYogi <= 75 || kehadiranYogi >= 50) {
            System.out.println("maaf anda belum lulus ujian agama dengan nilai B"+ " dengan kehadiran yogi lebih dari " + kehadiranYogi+"%");

        } else if (nilaiUjianYogi == 50 && kehadiranYogi >= 50) {
            System.out.println("maaf anda belum lulus ujian agama dengan nilai C"+ " dengan kehadiran yogi lebih dari " + kehadiranYogi+"%");

        }else if (nilaiUjianYogi >= 75 && kehadiranYogi >= 50) {
            System.out.println("selamat anda lulus ujian agama dengan nilai " + nilaiUjianYogi + " kategori nilai (A)" + " dengan kehadiran yogi lebih dari " + kehadiranYogi);

        } else if (kehadiranYogi <= 50){
            System.out.println("maaf anda belum lulus ujian agama dengan nilai (E) " + "karena kehadiran Yogi kurang dari " + kehadiranYogi + "%");
        }

        if (nilaiUjianMezi <= 75 && kehadiranMezi >= 50) {
            System.out.println("selamat anda lulus ujian agama dengan nilai " + nilaiUjianMezi + " kategori nilai (B)" + " dengan kehadiran mezi  " + kehadiranMezi +"%");

        } else if (nilaiUjianMezi == 50 && kehadiranMezi >= 50) {
            System.out.println("selamat anda lulus ujian agama dengan nilai " + nilaiUjianMezi + " kategori nilai (C)" + " dengan kehadiran mezi  " + kehadiranMezi+"%");

        }else if (nilaiUjianMezi >= 75 || kehadiranMezi >= 50) {
            System.out.println("selamat anda lulus ujian agama dengan nilai " + nilaiUjianMezi + " kategori nilai (A)" + " dengan kehadiran mezi  " + kehadiranMezi+"%");

        } else if (kehadiranAlfis <= 50){
            System.out.println("maaf anda belum lulus ujian agama dengan nilai E");
        }

    }
}
