package ma.enset.adapter.adapters;

import ma.enset.adapter.Hdmi;
import ma.enset.adapter.Vga;

public class HdmiVgaAdapter implements Vga {
    private Hdmi hdmi;

    public HdmiVgaAdapter(Hdmi hdmi) {
        this.hdmi = hdmi;
    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }

    @Override
    public void print(String message) {
        System.out.println("[Adaptateur HDMI-VGA par composition] Conversion du signal VGA -> HDMI");
        byte[] data = message.getBytes();
        hdmi.view(data);
    }
}