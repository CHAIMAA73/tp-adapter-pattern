package ma.enset.adapter;

public class SuperVP implements Hdmi {
    @Override
    public void view(byte[] data) {
        System.out.println("[SuperVP HDMI] Projection haute définition : " + new String(data));
    }

    public void ajusterLuminosite(int niveau) {
        System.out.println("[SuperVP HDMI] Luminosité réglée à " + niveau + "%");
    }
}