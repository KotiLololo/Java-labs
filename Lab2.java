import java.util.Scanner;

public class Lab2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите значение x: ");
        double x = scanner.nextDouble();
        
        System.out.println("1. y = x^2 + 3x - 5: " + function1(x));
        System.out.println("2. y = sin(x) + cos(x): " + function2(x));
        System.out.println("3. y = ln(x + 1): " + function3(x));
        System.out.println("4. y = sqrt(x^2 + 1): " + function4(x));
        System.out.println("5. y = e^x - 2x: " + function5(x));
        System.out.println("6. y = |x - 5| + 3: " + function6(x));
        
        scanner.close();
    }
    
    public static double function1(double x) {
        return x * x + 3 * x - 5;
    }
    
    public static double function2(double x) {
        return Math.sin(x) + Math.cos(x);
    }
    
    public static double function3(double x) {
        if (x + 1 <= 0) {
            System.out.println("Ошибка: логарифм от неположительного числа");
            return Double.NaN;
        }
        return Math.log(x + 1);
    }
    
    public static double function4(double x) {
        return Math.sqrt(x * x + 1);
    }
    
    public static double function5(double x) {
        return Math.exp(x) - 2 * x;
    }
    
    public static double function6(double x) {
        return Math.abs(x - 5) + 3;
    }
}