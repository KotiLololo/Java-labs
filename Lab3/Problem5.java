public class Problem5 {
    public static void main(String[] args) {
        double x = Math.PI / 4;
        double y;
        if (x >= 0) {
            y = Math.cos(x) + Math.sin(x);
        } else {
            y = Math.tan(x) - Math.log(Math.abs(x));
        }
        System.out.println("y = " + y);
    }
}