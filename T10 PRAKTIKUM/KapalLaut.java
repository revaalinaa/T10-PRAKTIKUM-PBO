package T10;
public class KapalLaut extends Kendaraan {

    public KapalLaut(String merk, String model) {
        super(merk, model);
    }

    @Override
    public void info() {
        System.out.println("=== Data Kapal Laut ===");
        super.info();
    }
}
