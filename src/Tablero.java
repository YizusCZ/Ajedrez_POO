import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Tablero extends JPanel {
    private Figura[][] tablero;
    private JButton[][] botones;
    private Figura figuraSeleccionada;
    private int xSeleccionado, ySeleccionado;
    private Color turnoActual;
    private JLabel labelTurno;
    private Color colorCasilla1 = Color.WHITE;
    private Color colorCasilla2 = Color.BLACK;

    public Tablero() {
        setLayout(new BorderLayout());
        tablero = new Figura[8][8];
        botones = new JButton[8][8];
        inicializarTablero();
        agregarComponentes();
    }

    private void inicializarTablero() {
    for (int i = 0; i < 8; i++) {
        for (int j = 0; j < 8; j++) {
            tablero[i][j] = null;
        }
    }
    
        // PIEZAS NEGRAS
        tablero[0][0] = new Torre(Color.BLACK);
        tablero[0][1] = new Caballo(Color.BLACK);
        tablero[0][2] = new Alfil(Color.BLACK);
        tablero[0][3] = new Reina(Color.BLACK);
        tablero[0][4] = new Rey(Color.BLACK);
        tablero[0][5] = new Alfil(Color.BLACK);
        tablero[0][6] = new Caballo(Color.BLACK);
        tablero[0][7] = new Torre(Color.BLACK);

        for (int i = 0; i < 8; i++) {
            tablero[1][i] = new Peon(Color.BLACK);
            tablero[6][i] = new Peon(Color.WHITE);
    }

        // PIEZAS BLANCAS
        tablero[7][0] = new Torre(Color.WHITE);
        tablero[7][1] = new Caballo(Color.WHITE);
        tablero[7][2] = new Alfil(Color.WHITE);
        tablero[7][3] = new Reina(Color.WHITE);
        tablero[7][4] = new Rey(Color.WHITE);
        tablero[7][5] = new Alfil(Color.WHITE);
        tablero[7][6] = new Caballo(Color.WHITE);
        tablero[7][7] = new Torre(Color.WHITE);

        turnoActual = Color.WHITE;
    }

    private void agregarComponentes() {
        JPanel panelTablero = new JPanel(new GridLayout(8, 8));
        panelTablero.setPreferredSize(new Dimension(1000, 1000));

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JButton boton = new JButton();
                botones[i][j] = boton;
                
                if (tablero[i][j] != null) {
                    boton.setIcon(tablero[i][j].getIcono());
                }
                
                boton.setBackground((i + j) % 2 == 0 ? colorCasilla1 : colorCasilla2);
                
                final int columna = j;
                final int fila = i;

                boton.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        manejarMovimiento(columna, fila);
                    }
                });

                panelTablero.add(boton);
            }
        }

        labelTurno = new JLabel("Turno: " + (turnoActual == Color.WHITE ? "Blanco" : "Negro"), SwingConstants.CENTER);
        labelTurno.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel panelLetras = new JPanel(new GridLayout(1, 8));
        for (char c = 'A'; c <= 'H'; c++) {
            JLabel etiquetaLetra = new JLabel(String.valueOf(c), SwingConstants.CENTER);
            panelLetras.add(etiquetaLetra);
        }

        JPanel panelNumeros = new JPanel(new GridLayout(8, 1));
        for (int i = 8; i >= 1; i--) {
            JLabel etiquetaNumero = new JLabel(String.valueOf(i), SwingConstants.CENTER);
            panelNumeros.add(etiquetaNumero);
        }
        
        JPanel panelNumerosDerecha = new JPanel(new GridLayout(8, 1));
        for (int i = 8; i >= 1; i--) {
            JLabel etiquetaNumeroDerecha = new JLabel(String.valueOf(i), SwingConstants.CENTER);
            panelNumerosDerecha.add(etiquetaNumeroDerecha);
        }

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        panelPrincipal.add(panelTablero, BorderLayout.CENTER);
        panelPrincipal.add(labelTurno, BorderLayout.SOUTH);
        panelPrincipal.add(panelLetras, BorderLayout.NORTH);
        panelPrincipal.add(panelNumeros, BorderLayout.WEST);
        panelPrincipal.add(panelNumerosDerecha, BorderLayout.EAST);

        JButton botonTemas = new JButton("Temas");
        botonTemas.addActionListener(e -> mostrarMenuTemas(botonTemas));
        panelPrincipal.add(botonTemas, BorderLayout.NORTH);

        add(panelPrincipal, BorderLayout.CENTER);
    }

    private void mostrarMenuTemas(JButton botonTemas) {
        JPopupMenu menuTemas = new JPopupMenu();
        JMenuItem temaBlancoNegro = new JMenuItem("Tablero Blanco y Negro");
        JMenuItem temaBlancoMorado = new JMenuItem("Tablero Blanco y Morado"); // TEMA PARA ERIKA :3

        temaBlancoNegro.addActionListener(event -> cambiarTema(Color.WHITE, Color.BLACK));
        temaBlancoMorado.addActionListener(event -> cambiarTema(Color.WHITE, new Color(128, 0, 128)));

        menuTemas.add(temaBlancoNegro);
        menuTemas.add(temaBlancoMorado);
        menuTemas.show(botonTemas, 0, botonTemas.getHeight());
    }

    private void cambiarTema(Color color1, Color color2) {
        colorCasilla1 = color1;
        colorCasilla2 = color2;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                botones[i][j].setBackground((i + j) % 2 == 0 ? colorCasilla1 : colorCasilla2);
            }
        }
    }

    private void manejarMovimiento(int x, int y) {
        if (figuraSeleccionada != null) {
            if (figuraSeleccionada.validarMovimiento(xSeleccionado, ySeleccionado, x, y, tablero)) {
                Figura figuraOriginal = tablero[y][x];
                tablero[y][x] = figuraSeleccionada;
                tablero[ySeleccionado][xSeleccionado] = null;
                

                if (peonCoronado(y, x)) {
                    actualizarTablero(x, y);
                    coronarPeon(y, x);
                } else if (!estaEnJaque(turnoActual)) {
                    actualizarTablero(x, y);
                } else {
                    revertirMovimiento(figuraOriginal, x, y);
                    JOptionPane.showMessageDialog(this, "Movimiento inválido, deja a tu rey en jaque");
                }

                figuraSeleccionada = null;
                resetearColores();
            } else {
                seleccionarFigura(x, y);
            }
        } else {
            seleccionarFigura(x, y);
        }
    }

    private boolean peonCoronado(int y, int x) {
        if (tablero[y][x] instanceof Peon) {
            return (turnoActual == Color.WHITE && y == 0) || (turnoActual == Color.BLACK && y == 7);
        }
        return false;
    }
    
    private void coronarPeon(int y, int x) {
        String[] opciones = {"Reina", "Torre", "Alfil", "Caballo"};
        ImageIcon coronar1 = new ImageIcon(getClass().getResource("/Imagenes/Coronar.png"));
        Image redcoronar1 = coronar1.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        ImageIcon coronaricon = new ImageIcon(redcoronar1);
        String seleccion = (String) JOptionPane.showInputDialog(this, "Coronar peón como:", "Coronación", JOptionPane.QUESTION_MESSAGE, coronaricon, opciones, opciones[0]);
    
        if (seleccion != null) {
            Figura nuevaFigura = null;
            switch (seleccion) {
                case "Reina" -> {
                    if (turnoActual == Color.BLACK) {
                        nuevaFigura = new Reina(Color.WHITE);}
                    if (turnoActual == Color.WHITE) {
                        nuevaFigura = new Reina(Color.BLACK);
                    }
                }
                case "Torre" -> {
                    if (turnoActual == Color.BLACK) {
                        nuevaFigura = new Torre(Color.WHITE);}
                    else if (turnoActual == Color.WHITE) {
                        nuevaFigura = new Torre(Color.BLACK);
                    }
                }
                case "Alfil" -> {
                    if (turnoActual == Color.BLACK) {
                        nuevaFigura = new Alfil(Color.WHITE); }
                    else if (turnoActual == Color.WHITE) {
                        nuevaFigura = new Alfil(Color.BLACK);
                    }
                }
                case "Caballo" -> {
                    if (turnoActual == Color.BLACK) {
                        nuevaFigura = new Caballo(Color.WHITE);}
                    else if (turnoActual == Color.WHITE) {
                        nuevaFigura = new Caballo(Color.BLACK);
                    }
                }
                default -> {
                    return; 
                }
            }
    
            tablero[y][x] = nuevaFigura;
            botones[y][x].setIcon(nuevaFigura.getIcono());
        }
    }
    

    private void seleccionarFigura(int x, int y) {
        resetearColores();
        figuraSeleccionada = null;
        if (tablero[y][x] != null && tablero[y][x].getColor() == turnoActual) {
            figuraSeleccionada = tablero[y][x];
            xSeleccionado = x;
            ySeleccionado = y;
            resaltarMovimientosValidos(x, y);
        }
    }

    private void actualizarTablero(int x, int y) {
        botones[y][x].setIcon(figuraSeleccionada.getIcono());
        botones[ySeleccionado][xSeleccionado].setIcon(null);
    
        turnoActual = (turnoActual == Color.WHITE) ? Color.BLACK : Color.WHITE;
        labelTurno.setText("Turno: " + (turnoActual == Color.WHITE ? "Blanco" : "Negro"));
    
        if (estaEnJaque(turnoActual)) {
            if (estaEnJaqueMate(turnoActual)) {
                int opcion = JOptionPane.showConfirmDialog(this, "¡Jaque mate! " + (turnoActual == Color.WHITE ? "Negras" : "Blancas") + " ganan.\n¿Quieres reiniciar el juego?", "Jaque Mate", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    reiniciarJuego();
                }
            } else {
                JOptionPane.showMessageDialog(this, "¡Jaque!");  // Mostrar mensaje de jaque
            }
        }
    }
    
    
    private void reiniciarJuego() {
        inicializarTablero();
    
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                botones[i][j].setIcon(tablero[i][j] != null ? tablero[i][j].getIcono() : null);
                botones[i][j].setBackground((i + j) % 2 == 0 ? colorCasilla1 : colorCasilla2);
            }
        }

        turnoActual = Color.WHITE;
        labelTurno.setText("Turno: Blanco");

        figuraSeleccionada = null;
        resetearColores();
    }



    private void revertirMovimiento(Figura figuraOriginal, int x, int y) {
        tablero[ySeleccionado][xSeleccionado] = figuraSeleccionada;
        tablero[y][x] = figuraOriginal;
    }

    private void resaltarMovimientosValidos(int x, int y) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (figuraSeleccionada.validarMovimiento(xSeleccionado, ySeleccionado, j, i, tablero)) {
                    botones[i][j].setBackground(Color.GREEN);
                }
            }
        }
    }

    private void resetearColores() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                botones[i][j].setBackground((i + j) % 2 == 0 ? colorCasilla1 : colorCasilla2);
            }
        }
    }
    
    private boolean estaEnJaque(Color color) {
        int[] posicionRey = obtenerPosicionRey(color);
        int xRey = posicionRey[0];
        int yRey = posicionRey[1];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Figura figura = tablero[i][j];
                if (figura != null && figura.getColor() != color && figura.validarMovimiento(j, i, xRey, yRey, tablero)) {
                    return true; 
                }
            }
        }
        return false; 
    }

    private boolean estaEnJaqueMate(Color color) {
        int[] posicionRey = obtenerPosicionRey(color);
        int xRey = posicionRey[0];
        int yRey = posicionRey[1];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Figura figura = tablero[i][j];
                if (figura != null && figura.getColor() == color) {
                    for (int x = 0; x < 8; x++) {
                        for (int y = 0; y < 8; y++) {
                            if (figura.validarMovimiento(j, i, x, y, tablero)) {
                                Figura figuraOriginal = tablero[y][x];
                                tablero[y][x] = figura;
                                tablero[i][j] = null;
                                boolean sigueEnJaque = estaEnJaque(color);
                                tablero[i][j] = figura;
                                tablero[y][x] = figuraOriginal;

                                if (!sigueEnJaque) {
                                    return false; 
                                }
                            }
                        }
                    }
                }
            }
        }
        return true; 
    }

    private int[] obtenerPosicionRey(Color color) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Figura figura = tablero[i][j];
                if (figura instanceof Rey && figura.getColor() == color) {
                    return new int[]{j, i}; 
                }
            }
        }
        return null; 
    }
}
