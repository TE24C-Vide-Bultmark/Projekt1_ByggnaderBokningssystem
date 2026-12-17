public class Garage extends Forrad{
    private float bilarea;

    public Garage(int pris, String adress, String agare, float forradArea, float bilarea){
        super(pris, adress, agare, forradArea);
        this.bilarea = bilarea;
    }

    @Override
    public String Tostring() {
        return "Pris: " + pris + "kkr , Adress: " + adress + ", Ägare: " + agare + ", Förrådarea: " + forradArea + ", Bilarea: " + bilarea;
    }
}
