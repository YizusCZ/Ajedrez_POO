import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ajedrez PvP");
        Tablero tablero = new Tablero();

        ImageIcon ventanaicon = new ImageIcon(Main.class.getClassLoader().getResource("Imagenes/IconoPrincipal.png"));
        frame.setIconImage(ventanaicon.getImage());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.add(tablero);
        frame.setVisible(true);

        // Mostrar hilos disponibles
        int hilosDisponibles = Runtime.getRuntime().availableProcessors();
        System.out.println("Hilos disponibles: " + hilosDisponibles);
    }
}
