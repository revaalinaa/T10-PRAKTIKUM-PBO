package T10;

public abstract class Bentuk {

    protected double nilai1;
    protected double nilai2;

    // ABSTRACT METHOD 
    public abstract double luas();

    // Getter & Setter
    public double getNilai1() {
        return nilai1;
    }

    public void setNilai1(double nilai1) {
        this.nilai1 = nilai1;
    }

    public double getNilai2() {
        return nilai2;
    }

    public void setNilai2(double nilai2) {
        this.nilai2 = nilai2;
    }
}
