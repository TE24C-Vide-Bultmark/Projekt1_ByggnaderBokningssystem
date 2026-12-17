// Vide TE24b
// ett förråd är en byggnad med förrådsarea

public class Forrad extends Byggnad{
    protected float forradArea;
    
    public Forrad(int pris, String adress, String agare, float forradArea){
        super(pris, adress, agare);
        this.forradArea = forradArea;
    }

    @Override
    public String Tostring() {
        return "pris: " + pris + "kkr , adress: " + adress + ", agare: " + agare + ", Förrådarea: " + forradArea;
    }
}
