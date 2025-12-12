package T10;
public class Mobil extends Kendaraan{
 public Mobil(String merk, String model) {
        super(merk, model);
    }

    @Override
    public void info() {
        System.out.println("=== Data Mobil ===");
        super.info();
    }
}
