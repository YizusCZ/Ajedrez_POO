import java.awt.*;
import javax.swing.*;

public abstract class Figura {
    protected Color color;
    
    public Figura(Color color) {
        this.color = color;
    }
    
    public abstract ImageIcon getIcono();
    
    public abstract boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero);

    public Color getColor() {
        return color;
    }
}
