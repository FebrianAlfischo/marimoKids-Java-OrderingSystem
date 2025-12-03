public class ProductWithEncapsulation {
private String nama;
private Integer harga;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public Integer getHarga() {
        return harga;
    }

    public void setHarga(Integer harga) {
        if ( harga< 0){
            System.out.println(" Price cannot be negative");
            return;
        }
        this.harga = harga;
    }

    @Override
    public String toString() {
        return "ProductWithEncapsulation{" +
                "nama=' Rp" + nama + '\'' +
                ", harga=  Rp" + harga +
                '}';
    }
}
    /*
private String name;
private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price<0) {
            System.out.println(" Price cannot be negative");
            return;
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "ProductWithEncapsulation{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}

     */


