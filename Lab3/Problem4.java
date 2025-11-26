public class Problem4 {
    public static void main(String[] args) {
        double x = 0.5;
        double y;
        if (x < 0) {
            y = Math.sin(x) * Math.sin(x);
        } else if (x >= 0 && x <= 2) {
            y = Math.pow(x, 3) + 4;
        } else {
            y = 5 * Math.sqrt(x - 2);
        }
        System.out.println("y = " + y);
    }
}