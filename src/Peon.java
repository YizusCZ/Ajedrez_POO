import java.awt.*;
import javax.swing.*;

public class Peon extends Figura {
    public Peon(Color color) {
        super(color);
    }

    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/PeonNegro.png" : "/Imagenes/PeonBlanco.png";
        return new ImageIcon(getClass().getResource(ruta));
    }

    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        int direccion = (color == Color.WHITE) ? -1 : 1; // BLANCOS ARRIBA / NEGROS ABAJO
        int filaDestino = yDestino;
        int columnaDestino = xDestino;

        if (columnaDestino == xInicial && tablero[filaDestino][columnaDestino] == null) {
            if (filaDestino == yInicial + direccion) {
                return true;
            }
            // DOS CASILLAS DESDE LA POSICION INICIAL
            if ((filaDestino == yInicial + 2 * direccion) && (yInicial == (color == Color.WHITE ? 6 : 1)) && tablero[yInicial + direccion][xInicial] == null) {
                return true;
            }
        }
        // CAPTURA
        if (Math.abs(columnaDestino - xInicial) == 1 && filaDestino == yInicial + direccion) {
            if (tablero[filaDestino][columnaDestino] != null && tablero[filaDestino][columnaDestino].color != color) {
                return true; 
            }
        }

        return false; 
    }
}

