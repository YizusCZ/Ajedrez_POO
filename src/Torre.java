import java.awt.*;
import javax.swing.*;

public class Torre extends Figura {
    public Torre(Color color) {
        super(color);
    }

    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/TorreNegra.png" : "/Imagenes/Torre.png";
        return new ImageIcon(getClass().getResource(ruta));
    }

    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        // RESTRICCION DE MOVIMIENTOS
        if (xInicial < 0 || xInicial >= 8 || yInicial < 0 || yInicial >= 8 ||
            xDestino < 0 || xDestino >= 8 || yDestino < 0 || yDestino >= 8) {
            return false; 
        }

        // SOLO MOVIMIENTO RECTO
        if (xInicial != xDestino && yInicial != yDestino) {
            return false; 
        }

        if (xInicial == xDestino) {
            // EL MOVIMIENTO ES VERTICAL
            int dirY = (yDestino - yInicial) > 0 ? 1 : -1;
            for (int y = yInicial + dirY; y != yDestino; y += dirY) {
                if (y < 0 || y >= 8) {
                    return false;
                }
                if (tablero[y][xInicial] != null) {
                    return false; 
                }
            }
        } else {
            // MOVIMIENTO HORIZONTAL
            int dirX = (xDestino - xInicial) > 0 ? 1 : -1;
            for (int x = xInicial + dirX; x != xDestino; x += dirX) {
                if (x < 0 || x >= 8) {
                    return false;
                }
                if (tablero[yInicial][x] != null) {
                    return false; 
                }
            }
        }

        // HAY UNA PIEZA EN EL CAMINO?
        if (tablero[yDestino][xDestino] != null) {
            // NO CAPTURAS DEL MISMO COLOR
            if (tablero[yDestino][xDestino].color == this.color) {
                return false; 
            }
        }

        return true;
    }
}
