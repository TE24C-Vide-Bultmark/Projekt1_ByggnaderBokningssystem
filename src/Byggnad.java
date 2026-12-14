// Vide TE24b
// Denna klass beskriver en byggnad generellt, alla byggnader har pris, adress och ägare
// Klassen är abstract för att man inte ska kunna boka en ospecifierad byggnad

public abstract class Byggnad{
    protected int pris;
    protected String adress;
    protected String agare;

    public Byggnad(int pris, String adress, String agare){
        this.pris = pris;
        this.adress = adress;
        this.agare = agare;
    }

    public abstract String Tostring();
}