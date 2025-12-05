package mx.asignacion.cine;

import javax.swing.*;
import java.util.List;

public class ReportePorPeliculaDialog extends JDialog {
    private JTextArea textArea;

    public ReportePorPeliculaDialog(cartelera parent, boolean modal) {
        super(parent, modal);
        initComponents();
        mostrarReporte(parent.getCarteleraList(), parent.getBoletosVendidos());
    }

    private void initComponents() {
        setTitle("Reporte por Película");
        setSize(500, 400);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panel = new JPanel();
        panel.add(btnCerrar);

        setLayout(new java.awt.BorderLayout());
        add(scrollPane, java.awt.BorderLayout.CENTER);
        add(panel, java.awt.BorderLayout.SOUTH);
    }

    private void mostrarReporte(List<Pelicula> peliculas, List<Boleto> boletos) {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE POR PELÍCULA\n\n");
        for (Pelicula pelicula : peliculas) {
            sb.append("Película: ").append(pelicula.getNombre()).append(" - ").append(pelicula.getHora()).append("\n");
            int boletosVendidos = 0;
            double ganancia = 0;
            for (Boleto boleto : boletos) {
                if (boleto.getPelicula().equals(pelicula)) {
                    boletosVendidos++;
                    ganancia += boleto.getPrecio();
                }
            }
            sb.append("Boletos Vendidos: ").append(boletosVendidos).append("\n");
            sb.append("Total de Ganancia: $").append(ganancia).append("\n\n");
        }
        textArea.setText(sb.toString());
    }
}
