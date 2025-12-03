import java.util.HashMap;

public class breakcontinue {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            if (i == 4) {
                break;
            }
      //      System.out.println("apakah andai);

            String namaSaya = "Jhon Doe";
            String gender="F";

            System.out.println("Dear Mr. " + namaSaya.split(" ")[namaSaya.split(" ").length-1]);
            String[] setelahDiSplit = namaSaya.split(" ");
            int lenngth = setelahDiSplit.length;
            if (gender.equals("M")) {
                System.out.println("dear Mr. " + setelahDiSplit[lenngth - 1]);
            }else {
                System.out.println("Dear Ms. "+setelahDiSplit[lenngth-1]);
            }

            String [] fruitList ={"a,b,c,d"};
         //   String[] myfruit=new fruitlist

            HashMap<String, Integer>mappingHarga = new HashMap<>();
            mappingHarga.put("mango", 13000);
            mappingHarga.put("CheeseCuit", 12000);
            mappingHarga.put("pucok",14000);
            System.out.println(mappingHarga);

            Integer hargaMangoSago = mappingHarga.get("MangoSago");
            mappingHarga .remove("pucok");

            System.out.println(mappingHarga);
            System.out.println(hargaMangoSago);
            mappingHarga.clear();
            System.out.println(mappingHarga);

         //void panggilMethodSaaya
                System.out.println("ini method Saya");
            }

        }
    }

