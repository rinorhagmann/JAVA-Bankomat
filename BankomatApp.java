import java.util.Scanner;

public class BankomatApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Beispielkonto
        Konto konto = new Konto("Max Mustermann", 1000.0, "1234");

        System.out.println("Willkommen beim Bankomat!");
        System.out.print("Bitte geben Sie Ihre PIN ein: ");
        String pin = scanner.nextLine();

        if (!konto.pruefePin(pin)) {
            System.out.println("Falsche PIN. Zugriff verweigert.");
            return;
        }

        int wahl;
        do {
            clearScreen();

            System.out.println("--- Menü ---");
            System.out.println("1. Kontostand anzeigen");
            System.out.println("2. Geld einzahlen");
            System.out.println("3. Geld abheben");
            System.out.println("4. Beenden");
            System.out.print("Ihre Wahl: ");
            wahl = scanner.nextInt();

            switch (wahl) {
                case 1:
                    System.out.println("Aktueller Kontostand: " + konto.getKontostand() + " EUR");
                    break;
                case 2:
                    System.out.print("Betrag zum Einzahlen: ");
                    double einzahlung = scanner.nextDouble();
                    konto.einzahlen(einzahlung);
                    break;
                case 3:
                    System.out.print("Betrag zum Abheben: ");
                    double abhebung = scanner.nextDouble();
                    konto.abheben(abhebung);
                    break;
                case 4:
                    System.out.println("Vielen Dank. Auf Wiedersehen!");
                    break;
                default:
                    System.out.println("Ungültige Auswahl.");
            }

            if (wahl != 4) {
                System.out.println("\nDrücken Sie Enter, um zum Menü zurückzukehren...");
                scanner.nextLine(); // Wartet auf Enter
                scanner.nextLine(); 
            }

        } while (wahl != 4);

        scanner.close();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

class Konto {
    private String inhaber;
    private double kontostand;
    private String pin;

    public Konto(String inhaber, double startguthaben, String pin) {
        this.inhaber = inhaber;
        this.kontostand = startguthaben;
        this.pin = pin;
    }

    public String getInhaber() {
        return inhaber;
    }

    public double getKontostand() {
        return kontostand;
    }

    public boolean pruefePin(String eingabePin) {
        return this.pin.equals(eingabePin);
    }

    public void einzahlen(double betrag) {
        if (betrag > 0) {
            kontostand += betrag;
            System.out.println("Einzahlung erfolgreich.");
        } else {
            System.out.println("Ungültiger Betrag.");
        }
    }

    public void abheben(double betrag) {
        if (betrag > 0 && betrag <= kontostand) {
            kontostand -= betrag;
            System.out.println("Auszahlung erfolgreich.");
        } else {
            System.out.println("Nicht genügend Guthaben oder ungültiger Betrag.");
        }
    }
}
