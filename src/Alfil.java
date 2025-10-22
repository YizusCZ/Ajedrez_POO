import java.awt.*;
import javax.swing.*;

public class Alfil extends Figura {
    public Alfil(Color color) {
        super(color);
    }
    
    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/AlfilNegro.png" : "/Imagenes/Alfil.png";
        return new ImageIcon(getClass().getResource(ruta));
    }

    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        
        // MOVIMIENTO DIAGONAL
        if (Math.abs(xDestino - xInicial) == Math.abs(yDestino - yInicial)) {
            // CALCULAR PASO
            int pasoX = (xDestino > xInicial) ? 1 : -1;
            int pasoY = (yDestino > yInicial) ? 1 : -1;

            // CASILLAS EN EL CAMINO
            int x = xInicial + pasoX;
            int y = yInicial + pasoY;

            // RESTRICCION DE RECORRIDO (COMO SUFRI CON ESTO)
            while (x != xDestino && y != yDestino) {
                if (x < 0 || x >= 8 || y < 0 || y >= 8) {
                    return false; 
                }
                
                if (tablero[y][x] != null) {
                    return false; 
                }
                
                x += pasoX;
                y += pasoY;
            }

            // HAY PIEZA EN EL CAMINO?
            if (xDestino >= 0 && xDestino < 8 && yDestino >= 0 && yDestino < 8) {
                if (tablero[yDestino][xDestino] != null) {
                    // NO CAPTURAS DEL MISMO COLOR
                    if (tablero[yDestino][xDestino].color == this.color) {
                        return false; 
                    }
                }
            } else {
                return false; 
            }

            return true; 
        }

        return false; 
    }
}
