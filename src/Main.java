public class Main {
    public static void main(String[] args) {
        double height = 1.87;
        int weight = 98;
        BmiService service = new BmiService();
        double index = service.calculate(height, weight);
        System.out.println("Индекс массы тела = " + (int) index);
    }
}