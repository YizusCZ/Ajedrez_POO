import java.awt.*;
import javax.swing.*;

public class Caballo extends Figura {
    public Caballo(Color color) {
        super(color);
    }
    
    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/CaballoNegro.png" : "/Imagenes/Caballo.png";
        return new ImageIcon(getClass().getResource(ruta));
    }

    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        // DIFERENCIA DE POSICIONES
        int deltaX = Math.abs(xDestino - xInicial);
        int deltaY = Math.abs(yDestino - yInicial);

        // MOVIMIENTO EN FORMA DE L
        if ((deltaX == 2 && deltaY == 1) || (deltaX == 1 && deltaY == 2)) {
            // CASILLA DESTINO
            if (tablero[yDestino][xDestino] == null || tablero[yDestino][xDestino].color != color) {
                return true; 
            }
        }
        
        return false; 
    }
}
