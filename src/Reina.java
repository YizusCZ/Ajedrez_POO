import java.awt.*;
import javax.swing.*;

public class Reina extends Figura {
    public Reina(Color color) {
        super(color);
    }
    
    @Override
    public ImageIcon getIcono() {
        String ruta = (color == Color.BLACK) ? "/Imagenes/ReinaNegra.png" : "/Imagenes/Reina.png";
        return new ImageIcon(getClass().getResource(ruta));
    }
    
    @Override
    public boolean validarMovimiento(int xInicial, int yInicial, int xDestino, int yDestino, Figura[][] tablero) {
        int deltaX = xDestino - xInicial;
        int deltaY = yDestino - yInicial;

        // MOVIMIENTOS
        if (deltaX == 0 || deltaY == 0 || Math.abs(deltaX) == Math.abs(deltaY)) {
            int pasoX = Integer.compare(deltaX, 0); // 1, 0, -1
            int pasoY = Integer.compare(deltaY, 0); // 1, 0, -1

            // PIEZAS EN EL CAMINO
            int x = xInicial + pasoX;
            int y = yInicial + pasoY;
            while (x != xDestino || y != yDestino) {
                if (tablero[y][x] != null) {
                    return false; 
                }
                x += pasoX;
                y += pasoY;
            }

            // MISMO COLOR?
            if (tablero[yDestino][xDestino] == null || tablero[yDestino][xDestino].color != color) {
                return true; 
            }
        }
        
        return false; 
    }
}

