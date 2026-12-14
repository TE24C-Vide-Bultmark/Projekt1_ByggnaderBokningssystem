import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Byggnad> byggnader = new ArrayList<Byggnad>();
        while (true) { 
            IO.println("vad vill du göra?");
            IO.println("1) Lägg till en bokning");
            IO.println("2) Lista bokningar");
            IO.println("3) Ta bort en bokning");
            IO.println("4) Visa vinst");

            switch (IO.readln()) {
                case "1":
                    IO.println("Vilken sorts byggnad ska bokas?");
                    IO.println("1) En villa");
                    IO.println("1) Ett radhus");
                    IO.println("3) Ett förråd");
                    IO.println("4) Ett garage");
                    switch (IO.readln()) {
                        case "1" -> Bokningssystem.bokaVilla(byggnader);
                        case "2" -> Bokningssystem.bokaRadhus(byggnader);
                        case "3" -> Bokningssystem.bokaForrad(byggnader);
                        case "4" -> Bokningssystem.bokaGarage(byggnader);
                        default -> IO.println("Du skriv inte det du borde :'(");
                    }
                    case "2":
                        Bokningssystem.listaBokningar(byggnader);
                    case "3":
                        String adress = IO.readln("agne adressen av den byggnad du vill avboka: ");
                        Bokningssystem.avBoka(adress, byggnader);
                    case "4":
                        Bokningssystem.visaVinst(byggnader);
                default:
                    IO.println("Du skriv inte det du borde :'(");
            }
        }
    }
}
