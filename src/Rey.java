import java.awt.*;
import javax.swing.*;

public class Rey extends Figura {
    public Rey(Color color) {
        super(color);
    }

    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/ReyNegro.png" : "/Imagenes/Rey.png";
        return new ImageIcon(getClass().getResource(ruta));
    }
    
    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        // DIFERENCIA EN LAS POSICIONES
        int deltaX = Math.abs(xDestino - xInicial);
        int deltaY = Math.abs(yDestino - yInicial);

        // SOLO UNA CASILLA
        if ((deltaX <= 1 && deltaY <= 1) && !(deltaX == 0 && deltaY == 0)) {
            // VERIFICAR EXISTENCIA DE OTRA PIEZA
            if (tablero[yDestino][xDestino] == null || tablero[yDestino][xDestino].color != color) {
                return true; 
            }
        }
        
        return false; 
    }
}

