import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gestor_de_musica_constructor extends JFrame implements ActionListener {

    // Botones de listas
    private JButton btnMostrarListas;
    private JButton btnCrearLista;
    private JButton btnAgregarCancionLista;

    // Botones de artistas
    private JButton btnMostrarArtistas;
    private JButton btnCrearArtista;

    // Botones de canciones
    private JButton btnMostrarCanciones;
    private JButton btnCrearCancion;

    public Gestor_de_musica_constructor() {

        // Título de la ventana
        setTitle("Gestor de Música (Versión Principiante)");

        // Tamaño
        setSize(700, 500);

        // Cerrar ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Layout principal
        setLayout(new BorderLayout());

       
        // PANEL LISTAS
       
        JPanel panelListas = new JPanel();
        panelListas.setBorder(BorderFactory.createTitledBorder("Listas de Reproducción"));
        panelListas.setLayout(new GridLayout(3, 1));

        btnMostrarListas = new JButton("Mostrar listas");
        btnCrearLista = new JButton("Crear lista");
        btnAgregarCancionLista = new JButton("Agregar canción");

        // Agregar botones
        panelListas.add(btnMostrarListas);
        panelListas.add(btnCrearLista);
        panelListas.add(btnAgregarCancionLista);


        // PANEL ARTISTAS
        
        JPanel panelArtistas = new JPanel();
        panelArtistas.setBorder(BorderFactory.createTitledBorder("Artistas"));
        panelArtistas.setLayout(new GridLayout(2, 1));

        btnMostrarArtistas = new JButton("Mostrar artistas");
        btnCrearArtista = new JButton("Crear artista");

        panelArtistas.add(btnMostrarArtistas);
        panelArtistas.add(btnCrearArtista);

        
        // PANEL CANCIONES
        
        JPanel panelCanciones = new JPanel();
        panelCanciones.setBorder(BorderFactory.createTitledBorder("Canciones"));
        panelCanciones.setLayout(new GridLayout(2, 1));

        btnMostrarCanciones = new JButton("Mostrar canciones");
        btnCrearCancion = new JButton("Crear canción");

        panelCanciones.add(btnMostrarCanciones);
        panelCanciones.add(btnCrearCancion);

        // Agregar paneles a la ventana
        add(panelListas, BorderLayout.WEST);
        add(panelArtistas, BorderLayout.CENTER);
        add(panelCanciones, BorderLayout.EAST);

        // Registrar ActionListener (versión simple)
        btnMostrarListas.addActionListener(this);
        btnCrearLista.addActionListener(this);
        btnAgregarCancionLista.addActionListener(this);
        btnMostrarArtistas.addActionListener(this);
        btnCrearArtista.addActionListener(this);
        btnMostrarCanciones.addActionListener(this);
        btnCrearCancion.addActionListener(this);

        // Mostrar ventana
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Acción súper básica (estilo principiante)
        JButton btnPresionado = (JButton) e.getSource();

        JOptionPane.showMessageDialog(
                this,
                "Hiciste clic en: " + btnPresionado.getText()
        );
    }

    public static void main(String[] args) {
        new Gestor_de_musica_constructor(); // Crear la ventana
    }
}
