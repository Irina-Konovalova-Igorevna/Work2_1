public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        double rost = 1.87;
        int massa = 98;
        double index = service.calculate(rost, massa);
        System.out.println("Индекс массы тела = " + (int) index);
    }
}