// Diskon.java
public class Diskon extends MenuItem {
    // diskon dalam persen, contoh: 10 berarti 10%
    private double persentaseDiskon;

    public Diskon(String nama, double persentaseDiskon) {
        // harga bisa 0 karena ini bukan item yang dibayar
        super(nama, 0.0, "DISKON");
        this.persentaseDiskon = persentaseDiskon;
    }

    public double getPersentaseDiskon() {
        return persentaseDiskon;
    }

    public void setPersentaseDiskon(double persentaseDiskon) {
        this.persentaseDiskon = persentaseDiskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[DISKON] " + getNama() +
                " | Potongan: " + persentaseDiskon + "%");
    }
}
