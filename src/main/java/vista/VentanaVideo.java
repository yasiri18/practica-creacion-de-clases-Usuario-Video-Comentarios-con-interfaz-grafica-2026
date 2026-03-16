/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Usuario;
import modelo.Comentario;
import modelo.Video;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class VentanaVideo extends JFrame {

    // Componentes de la interfaz
    private JTextField txtUsuario;
    private JTextField txtComentario;
    private JTextArea areaComentarios;
    private JButton btnAgregar;
    
    // Objeto del modelo
    private Video video;

    public VentanaVideo() {
        // 1. Simulación de datos iniciales
        Usuario creador = new Usuario("Sensei Alfonso");
        video = new Video("Entrenamiento Ninja", "Tutorial avanzado de lógica de programación.", creador);

        // 2. Configuración de la Ventana
        setTitle("YouTube Simulator - " + video.getTitulo());
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en pantalla
        setLayout(new BorderLayout(10, 10));

        // --- SECCIÓN NORTE: Reproductor y Datos del Video ---
        JPanel panelNorte = new JPanel(new BorderLayout());

        // El "Frame" del video (Espacio en negro)
        JPanel panelReproductor = new JPanel(new GridBagLayout());
        panelReproductor.setBackground(Color.BLACK);
        panelReproductor.setPreferredSize(new Dimension(500, 280));
        
        JLabel iconoPlay = new JLabel("▶️");
        iconoPlay.setForeground(Color.WHITE);
        iconoPlay.setFont(new Font("Arial", Font.BOLD, 50));
        panelReproductor.add(iconoPlay); // Agrega un icono de Play en medio
        
        // Datos del video (Título y descripción)
        JPanel panelInfoVideo = new JPanel(new GridLayout(2, 1, 5, 5));
        panelInfoVideo.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        JLabel lblTitulo = new JLabel(video.getTitulo());
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        
        JLabel lblDetalles = new JLabel("Subido por: " + video.getAutor().getNombre() + " | " + video.getDescripcion());
        lblDetalles.setForeground(Color.GRAY);

        panelInfoVideo.add(lblTitulo);
        panelInfoVideo.add(lblDetalles);

        panelNorte.add(panelReproductor, BorderLayout.NORTH);
        panelNorte.add(panelInfoVideo, BorderLayout.CENTER);
        
        add(panelNorte, BorderLayout.NORTH);

        // --- SECCIÓN CENTRAL: Lista de Comentarios ---
        areaComentarios = new JTextArea();
        areaComentarios.setEditable(false);
        areaComentarios.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaComentarios.setLineWrap(true);
        areaComentarios.setWrapStyleWord(true);
        
        JScrollPane scrollComentarios = new JScrollPane(areaComentarios);
        scrollComentarios.setBorder(BorderFactory.createTitledBorder("Comentarios de la comunidad"));
        
        add(scrollComentarios, BorderLayout.CENTER);

        // --- SECCIÓN SUR: Formulario para comentar ---
        JPanel panelFormulario = new JPanel(new BorderLayout(5, 5));
        panelFormulario.setBorder(new EmptyBorder(10, 15, 10, 15));

        JPanel panelInputs = new JPanel(new GridLayout(2, 2, 5, 5));
        panelInputs.add(new JLabel("Tu Usuario:"));
        txtUsuario = new JTextField();
        panelInputs.add(txtUsuario);

        panelInputs.add(new JLabel("Escribe un comentario:"));
        txtComentario = new JTextField();
        panelInputs.add(txtComentario);

        btnAgregar = new JButton("Publicar Comentario");
        btnAgregar.setBackground(new Color(204, 0, 0)); // Rojo YouTube
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 12));

        panelFormulario.add(panelInputs, BorderLayout.CENTER);
        panelFormulario.add(btnAgregar, BorderLayout.SOUTH);

        add(panelFormulario, BorderLayout.SOUTH);

        // --- EVENTOS ---
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarComentarioLogica();
            }
        });
        
        // Cargar comentarios iniciales si hubiera
        actualizarListaComentarios();
    }

    private void agregarComentarioLogica() {
        String nombre = txtUsuario.getText().trim();
        String texto = txtComentario.getText().trim();

        if (nombre.isEmpty() || texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, escribe tu nombre y un comentario.");
            return;
        }

        // Crear modelo y guardar
        Usuario usuario = new Usuario(nombre);
        Comentario nuevoComentario = new Comentario(usuario, texto);
        video.agregarComentario(nuevoComentario);

        // Limpiar y actualizar
        actualizarListaComentarios();
        txtComentario.setText("");
        txtComentario.requestFocus();
    }

    private void actualizarListaComentarios() {
        areaComentarios.setText(""); // Limpiar área
        for (Comentario c : video.getComentarios()) {
            areaComentarios.append("@" + c.getAutor().getNombre() + ":\n");
            areaComentarios.append(c.getTexto() + "\n");
            areaComentarios.append("______________________________________\n\n");
        }
    }
}
