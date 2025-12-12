package T10;
public class Kendaraan {
    protected String merk;
    protected String model;

    public Kendaraan(String merk, String model) {
        this.merk = merk;
        this.model = model;
    }

    public void info() {
        System.out.println("Merk : " + merk);
        System.out.println("Model: " + model);
    }
}
