public class BmiService {
    private double height;
    private double weight;

    public BmiService(double height, double weight) {
        this.height = height;
        this.weight = weight;
    }

    public double calculate() {
        return weight / height / height;
    }
}
