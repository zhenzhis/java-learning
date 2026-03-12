public class Test {
    private static int a = 300, b = 1000;
    private static double x = 400.0, y = 5.35;

    public static void main(String[] args) {
        printResults();
        System.out.println(trim(123.456));
        System.out.println(trim(1234.56));
        System.out.println(trim(1234.0));
        System.out.println(trim(123.4));
    }

    public static void printResults() {
        System.out.println(b / 300.0);
        System.out.println(x + b/a);
        System.out.println((x + a) / b);
        System.out.println(x + a/b);
        System.out.println((int) (y * 4));
        System.out.println((int)y * 4.0);
        System.out.println(x + b / (double)a);
        System.out.println(b % a);
    }

    public static double trim(double n) {
        return (int)(n * 10) / 10.0;
    }
}