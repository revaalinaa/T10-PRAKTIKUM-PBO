package T10;
public class Pesawat extends Kendaraan {

    public Pesawat(String merk, String model) {
        super(merk, model);
    }

    @Override
    public void info() {
        System.out.println("=== Data Pesawat ===");
        super.info();
    }
}
