// Vide TE24b
// Denna klass hanterar logiken, dvs alla metoder som används för att hantera bokningar

import java.util.ArrayList;

public class Bokningssystem {
    public static ArrayList<Byggnad> byggnader = new ArrayList<Byggnad>();

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som
    // parameter
    public static void listaBokningar(ArrayList<Byggnad> byggnader) {
        for (Byggnad byggnad : byggnader) {
            IO.println(byggnad.Tostring());
        }
    }

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som
    // parameter
    public static void avBoka(String adress, ArrayList<Byggnad> byggnader) {
        for (Byggnad byggnad : byggnader) {
            if (byggnad.adress == adress) {
                byggnader.remove(byggnad);
            }
        }
    }

    // jag behövde dela upp boka-metoden i flera metoder
    public static void bokaVilla(ArrayList<Byggnad> byggnader) {
        int pris = valtNummer(1, 1000000, "Pris i kkr (1-1000000): ");
        String adress = IO.readln("adress: ");
        String agare = IO.readln("ägare: ");
        int antalRum = valtNummer(1, 100, "Antal rum (1-100): ");
        Villa bokning = new Villa(pris, adress, agare, antalRum);
        byggnader.add(bokning);
    }

    public static void bokaRadhus(ArrayList<Byggnad> byggnader){
        int pris = valtNummer(1, 1000000, "Pris i kkr (1-1000000): ");
        String adress = IO.readln("adress: ");
        String agare = IO.readln("ägare: ");
        int antalRum = valtNummer(1, 100, "Antal rum (1-100): ");
        int rad = valtNummer(1, 1000, "Rad (1-1000): ");
        Radhus bokning = new Radhus(pris, adress, agare, antalRum, rad);
        byggnader.add(bokning);
    }

    public static void bokaForrad(ArrayList<Byggnad> byggnader) {
        int pris = valtNummer(1, 1000000, "Pris i kkr (1-1000000): ");
        String adress = IO.readln("adress: ");
        String agare = IO.readln("ägare: ");
        float forradArea = valtNummer(1, 1000, "Förrådarea i kvadratmeter (1-100): ");
        Forrad bokning = new Forrad(pris, adress, agare, forradArea);
        byggnader.add(bokning);
    }

    public static void bokaGarage(ArrayList<Byggnad> byggnader) {
        int pris = valtNummer(1, 1000000, "Pris i kkr (1-1000000): ");
        String adress = IO.readln("adress: ");
        String agare = IO.readln("ägare: ");
        float forradArea = valtNummer(1, 1000, "Förrådarea i kvadratmeter (1-100): ");
        float bilarea = valtNummer(1, 1000, "Bilarea i kvadratmeter (1-100): ");
        Garage bokning = new Garage(pris, adress, agare, forradArea, bilarea);
        byggnader.add(bokning);
    }

    // Denna metod stämmer inte överrens med UML-diagramet då den krävde Arrayen som
    // parameter
    public static void visaVinst(ArrayList<Byggnad> byggnader) {
        int vinst = 0;
        for (Byggnad byggnad : byggnader) {
            vinst += byggnad.pris;
        }
        IO.println("vinst: " + vinst);
    }

    // Denna metod var inte med i UML-diagrammet då jag kom på att den behövdes
    // efteråt
    static int valtNummer(int min, int max, String meddelande) {
        int val = 0;
        boolean valSaknas = true;
        String val_s = "saknas";
        while (valSaknas) {
            val_s = IO.readln(meddelande);
            try {
                val = Integer.parseInt(val_s);
                valSaknas = false;
            } catch (Exception e) {
                IO.println("skriv med siffror");
            }
            if (!valSaknas) {
                if (val < min) {
                    valSaknas = true;
                    IO.println("talet var för litet");
                } else if (val > max) {
                    valSaknas = true;
                    IO.println("talet var för stort");
                }
            }
        }
        return val;
    }
}
