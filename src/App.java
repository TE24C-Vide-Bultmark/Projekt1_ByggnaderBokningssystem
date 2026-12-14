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
                    break;
            
                default:
                    break;
            }
        }
    }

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
