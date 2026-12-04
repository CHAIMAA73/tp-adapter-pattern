package ma.enset.adapter;

public class TV implements Hdmi {
    @Override
    public void view(byte[] data) {
        System.out.println("[TV HDMI] Affichage : " + new String(data));
    }
}