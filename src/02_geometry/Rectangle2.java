public class Rectangle2 {
    private int length = 20;
    private int width = 10;

    public void swap2Sides() {
        length = width;
    }

    private int depth = 5;

    public void swap3Sides() {
        length = width;
        width = depth;
        depth = length;
    }

    public void swap3SidesAdvanced() {
        length = width;
        depth = width;
        width = length;
    }
}
