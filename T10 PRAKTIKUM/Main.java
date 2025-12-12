package T10;
public class Main {
    public static void main(String[] args) {
        Bentuk[] data = {
            new PersegiPanjang(4, 6),
            new BujurSangkar(5),
            new Segitiga(4, 7),
            new Lingkaran(3)
        };

        for (Bentuk b : data) {
            System.out.println("Luas = " + b.luas());
        }
    }
}
