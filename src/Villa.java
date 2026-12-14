// Vide TE24b
// denna klass beskriver en villa som är en sorts byggnad med rum

public class Villa extends Byggnad implements PrisPerRum{
    private int antalRum;

    public Villa(int pris, String adress, String agare, int antalRum){
        super(pris, adress, agare);
        this.antalRum = antalRum;
    }

    @Override
    public String Tostring() {
        return "pris: " + pris + ", adress: " + adress + ", agare: " + agare + ", antal rum: " + antalRum + ", Pris/Rum: "+ BeraknaPrisPerRum(pris, antalRum);
    }

    public float BeraknaPrisPerRum(int pris, int antalRum){
        return (float)pris/(float)antalRum;
    }
}
