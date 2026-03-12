public class Voiture {
    private int age = 0;
    private int horsepower = 0;

    public void addYear() {
        age = age + 1;
    }

    public void removeYear() {
        age = age - 1;
    }

    public double getPower() {
        return horsepower * 0.735499;
    }

    public void tuneUp() {
        horsepower = (int)(horsepower * 1.2);
    }

    public void printInfo() {
        System.out.println("Age: " + age + "years / Horsepower: " + horsepower);
    }
}
