package T10;
public class Segitiga extends Bentuk {
    double alas, tinggi;

    public Segitiga(double a, double t) {
        this.alas = a;
        this.tinggi = t;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    } 
}
