// Vide TE24b
// ett radhus är en byggnad med flera rum och finns på en specifik rad

public class Radhus extends Byggnad implements PrisPerRum{
    private int antalRum;
    private int rad;

    public Radhus(int pris, String adress, String agare, int antalRum, int rad){
        super(pris, adress, agare);
        this.antalRum = antalRum;
        this.rad = rad;
    }

    @Override
    public String Tostring() {
        return "pris: " + pris + "kkr , adress: " + adress + ", agare: " + agare + ", antal rum: " + antalRum + ", rad: " + rad + ", antal rum: " + antalRum + ", Pris/Rum: "+ BeraknaPrisPerRum(pris, antalRum) + "kkr/rum";
    }

    public float BeraknaPrisPerRum(int pris, int antalRum){
        return (float)pris/(float)antalRum;
    }
}
