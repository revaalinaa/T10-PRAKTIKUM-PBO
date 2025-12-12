package T10;
public class PersegiPanjang extends Bentuk{
       double panjang, lebar;

    public PersegiPanjang(double p, double l) {
        this.panjang = p;
        this.lebar = l;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}
