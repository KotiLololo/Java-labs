public class Problem6 {
    public static void main(String[] args) {
        double x = 2.0;
        if (x <= 0) {
            System.out.println("Ошибка: логарифм не определен");
        } else {
            double y = Math.exp(x) + Math.log(x) - Math.pow(x, 2);
            System.out.println("y = " + y);
        }
    }
}