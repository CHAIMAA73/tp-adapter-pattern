package ma.enset.adapter;

public class Main {
    public static void main(String[] args) {
        UniteCentrale uc = new UniteCentrale();

        System.out.println("===== 1. Écran VGA branché directement =====");
        uc.setVga(new Ecran());
        uc.print("Bonjour depuis l'unité centrale");

        // uc.setVga(new TV());  // ERREUR de compilation : TV est HDMI, pas VGA
    }
}