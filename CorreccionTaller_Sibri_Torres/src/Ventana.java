import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;

public class Ventana {
    private JPanel Principal;
    private JTextField txtCliente;
    private JComboBox cboPelicula;
    private JSpinner spiEntradas;
    private JButton btnComprar;
    private JButton btnLimpiar;
    private JButton btnListar;
    private JTextArea txtListar;
    private JLabel lblVendidosXmen;
    private JLabel lblVendidosMario;
    private JLabel lblVendidosBatman;
    private JLabel lblDispXmen;
    private JLabel lblDispMario;
    private JLabel lblDispBatman;
    private JLabel lblTotal;

    private ColaCine cola = new ColaCine();
    private final int CAPACIDAD = 23;
    private int vendidosXmen = 0;
    private int vendidosMario = 0;
    private int vendidosBatman = 0;
    private float total = 0f;

    public Ventana() {

        spiEntradas.setModel(new SpinnerNumberModel(1, 1, 4, 1));
        cboPelicula.setModel(new DefaultComboBoxModel<>(new String[]{"XMEN", "MARIO", "BATMAN"}));
        txtListar.setEditable(false);
        txtListar.setLineWrap(true);
        txtListar.setWrapStyleWord(true);
        actualizarLabels();

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtCliente.setText(" ");
                txtListar.setText(" ");
                cboPelicula.setSelectedIndex(0);
                spiEntradas.setValue(1);
                txtCliente.requestFocus();
            }
        });

        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListar.setText(cola.toString());
            }
        });

        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cliente = txtCliente.getText().trim();
                String pelicula = cboPelicula.getSelectedItem().toString();
                int entradas = Integer.parseInt(spiEntradas.getValue().toString());

                // Validaciones simples (como en el ejemplo del profe)
                if (cliente.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese el nombre del cliente.");
                    return;
                }
                if (entradas < 1 || entradas > 4) {
                    JOptionPane.showMessageDialog(null, "No se puede exceder más de 4 entradas.");
                    return;
                }

                int vendidosActuales = getVendidos(pelicula);
                int disponibles = CAPACIDAD - vendidosActuales;
                if (entradas > disponibles) {
                    JOptionPane.showMessageDialog(null, "No hay suficientes asientos para:  "
                            + pelicula + ". Solo disponibles para:  " + disponibles);
                    return;
                }

                Comprar compra = new Comprar(cliente, pelicula, entradas,CAPACIDAD);
                cola.encolar(compra);
                sumarVendidos(pelicula, entradas);
                total += precioPelicula(pelicula) * entradas;

                actualizarLabels();
                txtListar.setText(cola.toString());
                JOptionPane.showMessageDialog(null, "Compra registrada correctamente.");
            }
        });
        lblTotal.addComponentListener(new ComponentAdapter() {});
        lblTotal.addComponentListener(new ComponentAdapter() {});
    }

    private void actualizarLabels() {
        lblVendidosXmen.setText("XMEN $2.25     -     Vendidas: " + vendidosXmen);
        lblDispXmen.setText("Disponibles: " + (CAPACIDAD - vendidosXmen));

        lblVendidosMario.setText("MARIO $3.25     -     Vendidas: " + vendidosMario);
        lblDispMario.setText("Disponibles: " + (CAPACIDAD - vendidosMario));

        lblVendidosBatman.setText("BATMAN $3.75     -     Vendidas: " + vendidosBatman);
        lblDispBatman.setText("Disponibles: " + (CAPACIDAD - vendidosBatman));

        lblTotal.setText("Total Recaudado: " + String.format("$ %.2f", total));
    }

    private void sumarVendidos(String pelicula, int cantidad) {
        if (pelicula.equals("XMEN")) vendidosXmen += cantidad;
        else if (pelicula.equals("MARIO")) vendidosMario += cantidad;
        else vendidosBatman += cantidad; // BATMAN
    }

    private int getVendidos(String pelicula) {
        if (pelicula.equals("XMEN")) return vendidosXmen;
        if (pelicula.equals("MARIO")) return vendidosMario;
        return vendidosBatman; // BATMAN
    }

    private float precioPelicula(String pelicula) {
        if (pelicula.equals("XMEN")) return 2.25f;
        if (pelicula.equals("MARIO")) return 3.25f;
        return 3.75f; // BATMAN
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Cine");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
