// Vide TE24b
// Denna klass hanterar logiken, dvs alla metoder som används för att hantera bokningar

import java.util.ArrayList;

public class Bokningssystem {
    static ArrayList<Byggnad> byggnader = new ArrayList<Byggnad>();

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som parameter
    public void listaBokningar(ArrayList<Byggnad> byggnader){
        for (Byggnad byggnad : byggnader) {
            IO.println(byggnad.Tostring());
        }
    }

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som parameter
    public void avBoka(String adress, ArrayList<Byggnad> byggnader){
        for (Byggnad byggnad : byggnader) {
            if (byggnad.adress == adress) {
                byggnader.remove(byggnad);
            }
        }
    }

    // jag behövde dela upp boka-metoden i flera metoder
    public void bokaVilla(ArrayList<Byggnad> byggnader, int pris, String adress, String agare, int antalRum){
        Villa bokning = new Villa(pris, adress, agare, antalRum);
        byggnader.add(bokning);
    }
    public void bokaRadhus(ArrayList<Byggnad> byggnader, int pris, String adress, String agare, int antalRum, int rad){
        Radhus bokning = new Radhus(pris, adress, agare, antalRum, rad);
        byggnader.add(bokning);
    }
    public void bokaForrad(ArrayList<Byggnad> byggnader, int pris, String adress, String agare, float forradArea){
        Forrad bokning = new Forrad(pris, adress, agare, forradArea);
        byggnader.add(bokning);
    }
    public void bokaGarage(ArrayList<Byggnad> byggnader, int pris, String adress, String agare, float forradArea, float bilarea){
        Garage bokning = new Garage(pris, adress, agare, forradArea, bilarea);
        byggnader.add(bokning);
    }

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som parameter
    public void visaVinst(ArrayList<Byggnad> byggnader){
        int vinst = 0;
        for (Byggnad byggnad : byggnader) {
            vinst+=byggnad.pris;
        }
        IO.println("vinst: " + vinst);
    }
}
