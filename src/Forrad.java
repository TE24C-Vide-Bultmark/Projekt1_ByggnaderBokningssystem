// Vide TE24b
// ett förråd är en byggnad med förrådsarea

public class Forrad extends Byggnad{
    protected float forradArea;
    
    public Forrad(int pris, String adress, String agare, float ForradArea){
        super(pris, adress, agare);
        this.forradArea = ForradArea;
    }

    @Override
    public String Tostring() {
        return "pris: " + pris + ", adress: " + adress + ", agare: " + agare + ", Förrådarea: " + forradArea;
    }
}
