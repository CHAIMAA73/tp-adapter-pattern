package ma.enset.adapter;

import ma.enset.adapter.adapters.HdmiVgaAdapter;
import ma.enset.adapter.adapters.HdmiVgaAdapterHeritage;

public class Main {
    public static void main(String[] args) {
        UniteCentrale uc = new UniteCentrale();

        System.out.println("===== 1. Écran VGA branché directement =====");
        uc.setVga(new Ecran());
        uc.print("Bonjour depuis l'unité centrale");

        // uc.setVga(new TV());  // ERREUR de compilation : TV est HDMI, pas VGA

        System.out.println("\n===== 2. TV HDMI branchée via l'adaptateur (composition) =====");
        HdmiVgaAdapter adapter = new HdmiVgaAdapter(new TV());
        uc.setVga(adapter);
        uc.print("Film sur la TV");

        System.out.println("\n===== 3. Même adaptateur, branché sur le vidéoprojecteur =====");
        adapter.setHdmi(new VideoProjecteur());
        uc.print("Présentation sur le vidéoprojecteur");

        System.out.println("\n===== 4. SuperVP HDMI branché via l'adaptateur (héritage) =====");
        HdmiVgaAdapterHeritage adapterHeritage = new HdmiVgaAdapterHeritage();
        adapterHeritage.ajusterLuminosite(80); // méthode héritée de SuperVP
        uc.setVga(adapterHeritage);
        uc.print("Conférence sur le SuperVP");
    }
}