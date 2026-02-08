package com.example;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Exercici 1: Fitxa de Videojoc
 * 
 * Aquesta aplicació permet crear una fitxa de videojoc
 * combinant JTextField, JComboBox, JSlider i JButton.
 * 
 * Listeners utilitzats:
 * - ActionListener → per al botó "Mostrar Fitxa"
 * - ChangeListener → per al JSlider de puntuació
 */
public class FitxaVideojoc extends JFrame implements ActionListener, ChangeListener {

    // --- Atributs de classe ---
    // Els declarem aquí perquè necessitem accedir-hi des dels mètodes
    // actionPerformed() i stateChanged(), no només dins del constructor.
    private JTextField txtNom;
    private JComboBox<String> cmbPlataforma;
    private JSlider sliderPuntuacio;
    private JLabel lblPuntuacio;  // Mostra el valor del slider en temps real
    private JLabel lblResultat;   // Mostra la fitxa completa

    public FitxaVideojoc() {
        // --- Configuració de la finestra ---
        this.setTitle("Fitxa de Videojoc");
        this.setSize(450, 350);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // GridLayout(7 files, 2 columnes) → organitza els components en graella
        // Cada fila tindrà: etiqueta a l'esquerra, component a la dreta
        this.setLayout(new GridLayout(7, 2, 10, 10));

        // --- Fila 1: Nom del videojoc ---
        this.add(new JLabel("Nom del videojoc:"));
        txtNom = new JTextField();
        this.add(txtNom);

        // --- Fila 2: Plataforma ---
        this.add(new JLabel("Plataforma:"));
        // JComboBox rep un array amb les opcions del desplegable
        String[] plataformes = {"PC", "PlayStation", "Xbox", "Nintendo Switch"};
        cmbPlataforma = new JComboBox<>(plataformes);
        this.add(cmbPlataforma);

        // --- Fila 3: Slider de puntuació ---
        this.add(new JLabel("Puntuació:"));
        // JSlider(mínim, màxim, valor inicial)
        sliderPuntuacio = new JSlider(0, 100, 50);
        sliderPuntuacio.setMajorTickSpacing(10);  // Marques grans cada 10
        sliderPuntuacio.setMinorTickSpacing(5);    // Marques petites cada 5
        sliderPuntuacio.setPaintTicks(true);        // Fa visibles les marques
        sliderPuntuacio.setPaintLabels(true);       // Mostra els números
        // Connectem el ChangeListener → cridarà stateChanged() quan mogui el slider
        sliderPuntuacio.addChangeListener(this);
        this.add(sliderPuntuacio);

        // --- Fila 4: Etiqueta dinàmica del slider ---
        this.add(new JLabel(""));  // Espai buit a l'esquerra
        lblPuntuacio = new JLabel("Puntuació: 50");
        this.add(lblPuntuacio);

        // --- Fila 5: Botó ---
        this.add(new JLabel(""));  // Espai buit a l'esquerra
        JButton btnMostrar = new JButton("Mostrar Fitxa");
        // Connectem l'ActionListener → cridarà actionPerformed() en fer clic
        btnMostrar.addActionListener(this);
        this.add(btnMostrar);

        // --- Fila 6-7: Resultat (ocupa 2 files visuals) ---
        this.add(new JLabel("Resultat:"));
        lblResultat = new JLabel("---");
        this.add(lblResultat);

        // --- Mostrar la finestra ---
        this.setVisible(true);
    }

    /**
     * stateChanged() → Es crida automàticament quan l'usuari mou el JSlider.
     * Actualitza l'etiqueta lblPuntuacio amb el valor actual.
     */
    @Override
    public void stateChanged(ChangeEvent evt) {
        // getValue() retorna la posició actual del slider (int entre 0 i 100)
        int valor = sliderPuntuacio.getValue();
        lblPuntuacio.setText("Puntuació: " + valor);
    }

    /**
     * actionPerformed() → Es crida automàticament en prémer el botó "Mostrar Fitxa".
     * Recull totes les dades i les mostra a lblResultat.
     * Si la puntuació < 50, mostra un avís amb JOptionPane.
     */
    @Override
    public void actionPerformed(ActionEvent evt) {
        // Recollim les dades de cada component
        String nom = txtNom.getText();
        // getSelectedItem() retorna un Object, el convertim a String amb casting
        String plataforma = (String) cmbPlataforma.getSelectedItem();
        int puntuacio = sliderPuntuacio.getValue();

        // Construïm el text de la fitxa
        String fitxa = "Joc: " + nom + " | Plataforma: " + plataforma + " | Puntuació: " + puntuacio + "/100";
        lblResultat.setText(fitxa);

        // Validació: si la puntuació és baixa, mostrem avís
        if (puntuacio < 50) {
            // JOptionPane.showMessageDialog(parent, missatge, títol, tipus)
            // WARNING_MESSAGE mostra una icona d'advertència groga
            JOptionPane.showMessageDialog(this,
                "Puntuació molt baixa!",
                "Avís",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // --- Punt d'entrada ---
    public static void main(String[] args) {
        new FitxaVideojoc();
    }
}