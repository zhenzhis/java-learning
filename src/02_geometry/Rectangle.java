public class Rectangle {
    private double longueur = 20.0;
    private double largeur = 10.0;

    public double calculateArea() {
        return longueur * largeur;
    }

    public double calculatePerimeter() {
        return 2 * (longueur + largeur);
    }

    private double profondeur = 2.0;

    public double calculateVolume() {
        return longueur * largeur * profondeur;
    }

    public void increaseSize() {
        longueur = longueur * 1.05;
    }

    public void reduceSize() {
        longueur = longueur * 0.95;
        largeur = largeur * 0.95;
    }

    public void reset() {
        longueur = 0.0;
        largeur = 0.0;
        profondeur = 0.0;
    }

    public void printInfo() {
        System.out.println("My length is " + longueur);
        System.out.println("My width is " + largeur);
        System.out.println("My profondeur is " + profondeur);
        System.out.println("My volume is " + calculateVolume() + "cm3");
    }

    public Rectangle(double plongueur, double plargeur, double pprofondeur) {
        longueur = plongueur;
        largeur = plargeur;
        profondeur = pprofondeur;

    }

    public Rectangle(double plongueur, double plargeur) {
        longueur = plongueur;
        largeur = plargeur;
    }

}
