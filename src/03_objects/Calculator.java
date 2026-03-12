public class Calculator {

    private double currentValue;
    private int operations;

    public Calculator() {
        currentValue = 0;
        operations = 0;
    }

    public void initialize() {
        currentValue = 0;
        operations = 0;
    }

    public void add(double number) {
        currentValue = currentValue + number;
        operations = operations + 1;
    }

    public void subtract(double number) {
        currentValue = currentValue - number;
        operations = operations + 1;
    }

    public void multiplyBy(double number) {
        currentValue = currentValue * number;
        operations = operations + 1;
    }

    public void divideBy(double number) {
        if (number != 0) {
            currentValue = currentValue / number;
            operations = operations + 1;
        } else {
            System.out.println("Error: division by zero.");
        }
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public int getOperations() {
        return operations;
    }

    public void printInfo() {
        System.out.println("Current Value = " + currentValue);
        System.out.println("Operations = " + operations);
    }
}

