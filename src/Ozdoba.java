public class Ozdoba {
    private String nazev;
    private String barva;
    private int velikost;
    private Ozdoba next;

    public Ozdoba(String nazev, String barva, int velikost) {
        this.nazev = nazev;
        this.barva = barva;
        this.velikost = velikost;
        this.next = null;
    }

    public String toString(){
        return nazev + "\t" + barva + "\t" + velikost;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public String getBarva() {
        return barva;
    }

    public void setBarva(String barva) {
        this.barva = barva;
    }

    public int getVelikost() {
        return velikost;
    }

    public void setVelikost(int velikost) {
        this.velikost = velikost;
    }

    public Ozdoba getNext() {
        return next;
    }

    public void setNext(Ozdoba next) {
        this.next = next;
    }
}
