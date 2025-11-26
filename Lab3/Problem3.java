public class Problem3 {
    public static void main(String[] args) {
        double x = 4.0;
        if (x == 3) {
            System.out.println("Ошибка: деление на ноль");
        } else {
            double y = (x + 5) / (x - 3);
            System.out.println("y = " + y);
        }
    }
}