package T10;
public class Main7 {
    public static void main(String[] args) {
        Kendaraan m = new Mobil("Toyota", "Avanza");
        Kendaraan p = new Pesawat("Garuda", "Boeing 737");
        Kendaraan k = new KapalLaut("Pelni", "KM Kelud");

        m.info();
        p.info();
        k.info();
    }
}
