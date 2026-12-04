package ma.enset.adapter.adapters;

import ma.enset.adapter.SuperVP;
import ma.enset.adapter.Vga;

public class HdmiVgaAdapterHeritage extends SuperVP implements Vga {
    @Override
    public void print(String message) {
        System.out.println("[Adaptateur HDMI-VGA par héritage] Conversion du signal VGA -> HDMI");
        byte[] data = message.getBytes();
        view(data); // méthode héritée de SuperVP
    }
}