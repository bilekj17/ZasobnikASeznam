import java.util.Scanner;

public class Zasobnik {
    Scanner in = new Scanner(System.in);
    private Ozdoba top = null;
    private int size = 0;
    public Zasobnik() {}

    public void add(String nazev, String barva, int velikost) {
        Ozdoba nov = new Ozdoba(nazev, barva, velikost);
        nov.setNext(top);
        top = nov;
        size++;
    }

    public void remove(){
        if(top == null && size == 0){
            System.out.println("prázdno");
        }
        Ozdoba data = top;
        top = data.getNext();
        size--;
    }

    public void printAll(){
        if(top != null){
            Ozdoba current = top;
            while(current != null){
                System.out.println(current.getNazev() + " " + current.getBarva() + " " + current.getVelikost());
                current = current.getNext();
            }
        }else{
            System.out.println("przedno");
        }
    }

    public void printLast(){
        if(top != null){
            Ozdoba data = top;
            System.out.println(data.getNazev() + " " + data.getBarva() + " " + data.getVelikost());
        }else{
            System.out.println("prazdno");
        }
    }

    public void printType(){
        if(top != null){
            String vstup = "";
            while(!vstup.equals("0")){
                System.out.println("Zadej 1 pro filtrování podle nazvu");
                System.out.println("Zadej 2 pro filtrování podle barvy");
                System.out.println("Zadej 3 pro filtrování podle obojího");
                System.out.println("Zadej 0 pro vracení k puvodnímu menu");
                vstup = in.nextLine();

                switch(vstup){
                    case "1":
                        System.out.println("Zadej nazev ozdoby");
                        String nazev = in.nextLine();
                        Ozdoba data = top;
                        while(data != null){
                            if (data.getNazev().equals(nazev)){
                                System.out.println(data.toString());
                            }
                            data = data.getNext();
                        }
                        break;
                    case "2":
                        System.out.println("Zadej barvu ozdoby");
                        String barva = in.nextLine();
                        Ozdoba dataB = top;
                        while(dataB != null){
                            if (dataB.getBarva().equals(barva)){
                                System.out.println(dataB.toString());
                            }
                            dataB = dataB.getNext();
                        }
                        break;
                    case "3":
                        System.out.println("Zadej nazev ozdoby");
                        String nazevv = in.nextLine();
                        System.out.println("Zadej barvu ozdoby");
                        String barvaa = in.nextLine();
                        Ozdoba dataV = top;
                        while(dataV != null){
                            if (dataV.getBarva().equals(barvaa) && dataV.getNazev().equals(nazevv)){
                                System.out.println(dataV.toString());
                            }
                            dataV = dataV.getNext();
                        }
                        break;
                    case "0":
                        break;
                    default:
                        System.out.println("chybně zadané údaje");
                }
            }
        }else{
            System.out.println("przedno");
        }
    }
}
