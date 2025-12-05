package mx.asignacion.cine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SeleccionAsientosDialog extends JDialog {
    private Pelicula pelicula;
    private JButton[][] asientosButtons;
    private JTextField txtNombreCliente;
    private JLabel lblPrecio;
    private JButton btnComprar;
    private JButton btnCancelar;
    private Cartelera parent;

    public SeleccionAsientosDialog(Cartelera parent, Pelicula pelicula, boolean modal) {
        super(parent, modal);
        this.parent = parent;
        this.pelicula = pelicula;
        initComponents();
        actualizarAsientos();
    }

    private void initComponents() {
        setTitle("Seleccionar Asiento - " + pelicula.getNombre());
        setSize(600, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelAsientos = new JPanel(new GridLayout(4, 4, 5, 5));
        asientosButtons = new JButton[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JButton btn = new JButton((i+1) + "-" + (j+1));
                btn.setPreferredSize(new Dimension(80, 80));
                btn.addActionListener(new AsientoActionListener(i, j));
                asientosButtons[i][j] = btn;
                panelAsientos.add(btn);
            }
        }

        JPanel panelInfo = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInfo.add(new JLabel("Nombre del Cliente (opcional):"));
        txtNombreCliente = new JTextField();
        panelInfo.add(txtNombreCliente);
        panelInfo.add(new JLabel("Precio:"));
        lblPrecio = new JLabel("$" + pelicula.getPrecio());
        panelInfo.add(lblPrecio);
        panelInfo.add(new JLabel(""));
        panelInfo.add(new JLabel(""));

        JPanel panelBotones = new JPanel();
        btnComprar = new JButton("Comprar Boleto");
        btnComprar.addActionListener(e -> comprarBoleto());
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());
        panelBotones.add(btnComprar);
        panelBotones.add(btnCancelar);

        add(panelAsientos, BorderLayout.CENTER);
        add(panelInfo, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void actualizarAsientos() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (pelicula.isAsientoDisponible(i, j)) {
                    asientosButtons[i][j].setBackground(Color.GREEN);
                    asientosButtons[i][j].setEnabled(true);
                } else {
                    asientosButtons[i][j].setBackground(Color.RED);
                    asientosButtons[i][j].setEnabled(false);
                }
            }
        }
    }

    private void comprarBoleto() {
        String nombreCliente = txtNombreCliente.getText().trim();
        if (nombreCliente.isEmpty()) {
            nombreCliente = "Anónimo";
        }
        // Find selected seat
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (asientosButtons[i][j].getBackground() == Color.BLUE) {
                    Boleto boleto = new Boleto(nombreCliente, pelicula, i, j);
                    pelicula.ocuparAsiento(i, j);
                    parent.agregarBoleto(boleto);
                    JOptionPane.showMessageDialog(this, "Boleto comprado exitosamente!\n" + boleto.toString());
                    dispose();
                    return;
                }
            }
        }
        JOptionPane.showMessageDialog(this, "Por favor seleccione un asiento.");
    }

    private class AsientoActionListener implements ActionListener {
        private int fila, columna;

        public AsientoActionListener(int fila, int columna) {
            this.fila = fila;
            this.columna = columna;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (pelicula.isAsientoDisponible(fila, columna)) {
                // Reset all buttons
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        if (pelicula.isAsientoDisponible(i, j)) {
                            asientosButtons[i][j].setBackground(Color.GREEN);
                        }
                    }
                }
                // Select this one
                asientosButtons[fila][columna].setBackground(Color.BLUE);
            }
        }
    }
}
