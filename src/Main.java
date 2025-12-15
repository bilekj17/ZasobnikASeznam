import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Zasobnik z = new Zasobnik();
        z.add("hvězda", "red", 2);
        z.add("ozdoba", "red", 2);
        z.add("řetěz", "red", 2);
        z.add("ozdoba", "red", 2);

        String vstup = "";

        while (!vstup.equals("0")) {
            System.out.println("Zadej 1 pro přidání");
            System.out.println("Zadej 2 pro odstranění");
            System.out.println("Zadej 3 pro nakouknutí na poosledního");
            System.out.println("Zadej 4 pro vypsání všech");
            System.out.println("Zadej 5 pro filtrování");
            System.out.println("Zadej 0 pro ukončení programu");
            vstup = in.nextLine();

            switch (vstup){
                case "1":
                    System.out.println("Zadej nazev ozdoby");
                    String nazev = in.nextLine();
                    System.out.println("Zadej barvu ozdoby");
                    String barva = in.nextLine();
                    System.out.println("Zadej velikost ozdoby");
                    int velikost = in.nextInt();
                    in.nextLine();
                    z.add(nazev, barva, velikost);
                    break;
                case "2":
                    z.remove();
                    break;
                case "3":
                    z.printLast();
                    break;
                case "4":
                    z.printAll();
                    break;
                case "5":
                    z.printType();
                    break;
                case "0":
                    break;
                default:
                    System.out.println("chybně zadáné informace");
            }
        }
    }
}