package pmm;

// Importa las clases necesarias para crear la ventana, los componentes gráficos y manejar eventos.
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Ventana principal del programa: permite guardar coordenadas, iniciar el juego
 * y verificar si el usuario hizo clic sobre una casilla configurada.
 */
public class inicio extends JFrame{

    // Matriz que representa una cuadrícula de 6 x 6.
    // Cada posición vale 1 cuando contiene un botón guardado y 0 cuando está vacía.
    private final int[][] pantalla = {{0, 0, 0, 0,0,0},
            {0, 0, 0, 0,0,0},
            {0, 0, 0, 0,0,0},
            {0, 0, 0, 0,0,0},
            {0, 0, 0, 0,0,0},
            {0, 0, 0, 0,0,0},
        };

    // Campos de texto donde el usuario escribe las coordenadas X y Y.
    private final JTextField coordenadax = new JTextField(10);
    private final JTextField coordenaday = new JTextField(10);

    // CardLayout permite cambiar entre el menú y la pantalla del juego.
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    // Nombres utilizados para identificar cada pantalla dentro del CardLayout.
    private static final String CARD_MENU = "MENU";
    private static final String CARD_GAME = "GAME";

    // Tamaño en píxeles de cada casilla de la cuadrícula.
    private final int tamaño = 100;

    // Configura la ventana principal y agrega las dos pantallas disponibles.
    public inicio(){
        setTitle("programa de un boton por matricez");
        setSize(600,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    
    // La pantalla de juego es CARD_GAME y el menú principal es CARD_MENU.
    mainPanel.add(crearPanel(), CARD_GAME);
    mainPanel.add(principal(), CARD_MENU);

    add(mainPanel);
    cardLayout.show(mainPanel,CARD_MENU);
    }

    /**
     * Crea el panel verde que representa la cuadrícula del juego.
     * Detecta los clics del mouse y llama a click() con sus coordenadas.
     */
    public JPanel crearPanel(){
        setSize(600,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel panel = new JPanel();
        panel.setBackground(new Color(40,66,38));
        panel.setPreferredSize(new Dimension(pantalla.length * tamaño,pantalla.length * tamaño));

        // Convierte el clic del mouse en coordenadas reales dentro del panel.
        panel.addMouseListener(new MouseAdapter() {
        @Override 
        public void mousePressed(MouseEvent e){
            click(e.getX(),e.getY());
        }
        });
        pack();
    
        return panel;
    }
     
    /**
     * Crea el menú principal con los campos de coordenadas y los botones de acción.
     */
    private JPanel principal(){
        setSize(600,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(600,600));

    // Contenedor del menú, organizado en cinco filas con separación vertical y horizontal.
    JPanel Panel2 = new JPanel(new GridLayout(5, 1, 10, 10));
    Panel2.setBackground(Color.white);
    Panel2.setBorder(new EmptyBorder(100,100,100,100));

        // Configura la ubicación de las etiquetas y los campos de texto.
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        Panel2.add(new JLabel("Coordenada X:"), gbc);
        gbc.gridx = 1;
        Panel2.add(coordenadax, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        Panel2.add(new JLabel("Coordenada Y:"), gbc);
        gbc.gridx = 1;
        Panel2.add(coordenaday, gbc);

        // Botón que valida las coordenadas ingresadas y las guarda en la matriz.
        JButton guardar = botones("guardar cordenadas");
        guardar.addActionListener(e -> {
            // Comprueba que ambos campos contengan información.
            if (coordenadax.getText().trim().isEmpty() || coordenaday.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa ambas coordenadas.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            // Comprueba que los valores sean números enteros positivos.
            }else if (!coordenadax.getText().trim().matches("\\d+") || !coordenaday.getText().trim().matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa valores numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            // Comprueba que las coordenadas estén dentro de los límites del panel.
            }else if (Integer.parseInt(coordenadax.getText().trim()) < 0 || Integer.parseInt(coordenadax.getText().trim()) >= pantalla[0].length * tamaño ||
                       Integer.parseInt(coordenaday.getText().trim()) < 0 || Integer.parseInt(coordenaday.getText().trim()) >= pantalla.length * tamaño) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa coordenadas dentro del rango válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            // Comprueba si ya existe un botón marcado en esa casilla.
            }else if (pantalla[Integer.parseInt(coordenaday.getText().trim()) / tamaño][Integer.parseInt(coordenadax.getText().trim()) / tamaño] == 1) {
                JOptionPane.showMessageDialog(this, "Ya existe un botón en esa posición.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            // Si la casilla está vacía, confirma que las coordenadas fueron aceptadas.
            }else if (pantalla[Integer.parseInt(coordenaday.getText().trim()) / tamaño][Integer.parseInt(coordenadax.getText().trim()) / tamaño] == 0) {
                JOptionPane.showMessageDialog(this, "Coordenadas guardadas correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }

        // Convierte las coordenadas de píxeles a índices de fila y columna.
        int x = Integer.parseInt(coordenadax.getText().trim()) / tamaño;
        int y = Integer.parseInt(coordenaday.getText().trim()) / tamaño;

        // Limpia los campos y marca la casilla correspondiente en la matriz.
        coordenadax.setText("");
        coordenaday.setText("");
        pantalla[y][x] = 1;
        });

        // Cambia desde el menú hacia la pantalla de juego.
        JButton boton = botones("iniciar");
        boton.addActionListener(e -> {
        cardLayout.show(mainPanel,CARD_GAME);
        }
        );

        // Restablece todas las posiciones de la matriz a vacías.
        JButton reiniciar = botones("reiniciar");
        reiniciar.addActionListener(e -> {
            for(int y=0;y < pantalla.length;y++){
                for(int x=0;x < pantalla[y].length;x++){
                pantalla[y][x] = 0;
                }
            }
        });

        // Solicita confirmación antes de cerrar la aplicación.
        JButton salir = botones("salir");
        salir.addActionListener(e -> {
                    int resp = JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas salir?",
                    "Salir",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp == JOptionPane.YES_OPTION) {
                dispose();
                System.exit(0);
            }
        });

    // Agrega los botones de acción al contenedor del menú.
    Panel2.add(guardar);
    Panel2.add(reiniciar);
    Panel2.add(boton);
    Panel2.add(salir);

    
    // Coloca el menú dentro del panel principal y centra la ventana.
    panel.add(Panel2);
    setLocationRelativeTo(null);

        return panel;
    }

        /**
         * Crea y configura el estilo común de todos los botones del menú.
         */
        private JButton botones(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        return btn;
    }

    /**
     * Evalúa el clic realizado dentro de la cuadrícula.
     * Convierte el píxel pulsado en una fila y columna y consulta la matriz.
     *
     * @param x posición horizontal del clic dentro del panel
     * @param y posición vertical del clic dentro del panel
     */
    public void click(int x, int y) {

    // Convierte la posición de píxeles a la columna y fila correspondientes.
    int c = x/tamaño;
    int f = y/tamaño;

    // Si la casilla contiene un botón guardado, ofrece regresar al menú.
    if (pantalla[f][c] == 1){
                 int resp = JOptionPane.showConfirmDialog(
                    this,
                    "¿desea regresar?",
                    "encontraste el boton",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp == JOptionPane.YES_OPTION) {
                cardLayout.show(mainPanel,CARD_MENU);
            }
    // Si la casilla está vacía, ofrece volver a intentarlo o regresar al menú.
    }else{
                         int resp = JOptionPane.showConfirmDialog(
                    this,
                    "¿desea volver a intentarlo?",
                    "no encontraste el boton",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp == JOptionPane.NO_OPTION) {
                cardLayout.show(mainPanel,CARD_MENU);
            }
        } 
    }

    // Método de inicio: crea la ventana y la muestra en el hilo gráfico de Swing.
    public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> {
            inicio ventana = new inicio();
            ventana.setVisible(true);
        });
    }
}