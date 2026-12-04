package ma.enset.adapter;

public class VideoProjecteur implements Hdmi {
    @Override
    public void view(byte[] data) {
        System.out.println("[Vidéoprojecteur HDMI] Projection : " + new String(data));
    }
}