package ma.enset.adapter;

public class Ecran implements Vga {
    @Override
    public void print(String message) {
        System.out.println("[Écran VGA] Affichage : " + message);
    }
}