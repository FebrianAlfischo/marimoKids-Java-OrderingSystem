public class product {
   String nama;

    Integer harga;

    public product(String nama, Integer harga) {
        this.nama = nama;
        this.harga = harga;
    }

    @Override
    public String toString() {
        return "product{" +
                "nama='" + nama + '\'' +
                ", harga=" + harga +
                '}';
    }

/*   String name;
    double price;



    public product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public product() {
    }

    @Override
    public String toString() {
        return "product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';

  */
    }
