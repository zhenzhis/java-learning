public class MathUtils {
    public void printResults() {
        System.out.println(Math.pow(5, 3));
        System.out.println(Math.abs(-10));
        System.out.println(Math.round(10.5555));
        System.out.println(Math.sqrt(81));
        System.out.println(2 * Math.PI * Math.pow(10, 2));
        System.out.println(Math.sqrt(5 + 10));
        System.out.println(Math.sqrt(Math.pow(9, 3)));
    }

    public int getMin(int pA, int pB) {
        return Math.min(pA, pB);
    }

    public int getSquare(int pN) {
        return pN * pN;
    }

    public int getRandom(int pMin, int pMax) {
        if (pMin > pMax) {
            int temp = pMin;
            pMin = pMax;
            pMax = temp;
        }
        return (int) (Math.random() * (pMax - pMin + 1)) + pMin;
    }
}
