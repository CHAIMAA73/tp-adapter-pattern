package ma.enset.adapter;

public class UniteCentrale {
    private Vga vga;

    public void setVga(Vga vga) {
        this.vga = vga;
    }

    public void print(String message) {
        if (vga == null) {
            System.out.println("Aucun périphérique VGA branché !");
            return;
        }
        vga.print(message);
    }
}