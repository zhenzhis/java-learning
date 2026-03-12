public class learn {
    String nom = "Felix";
    String message = "Bonjour" + nom;

    int age = 17;
    String ageText = "" + age;

    double x = 9.0;
    double racine = Math.sqrt(x);
    double puissance = Math.pow(2, 3);

    int a = 5;
    int b = 10;

    int temp = a;a=b;b=temp;

    System.out.println("a: "+a+", b "+b);

    if(note>=30)
    {
        System.out.println("Pass");
    }

    if(age>=18)
    {
        System.out.println("Majeur");
    }else
    {
        System.out.println("Mineur");
    }

    int n = 10;

    if(n>0)
    {
        System.out.println("Positif");
    }else if(n<0)
    {
        System.out.println("Negatif");
    }else
    {
        System.out.println("Zero");
    }

}
