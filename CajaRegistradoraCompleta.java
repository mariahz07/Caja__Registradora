import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class CajaRegistradoraCompleta extends JFrame {
    private JComboBox<Integer> comboDenominaciones;
    private JTextField txtExistencia, txtValorDevolver;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Control interno (mapa)
    private Map<Integer, Integer> inventarioCaja = new HashMap<>();

    public CajaRegistradoraCompleta() {
        setTitle("Caja Registradora");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        //Entrada de datos
        JPanel panelControles = new JPanel(new GridLayout(2, 1));
        
        // Actualizar Existencia
        JPanel fila1 = new JPanel(new FlowLayout());
        fila1.add(new JLabel("Denominación:"));
        Integer[] opciones = {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
        comboDenominaciones = new JComboBox<>(opciones);
        fila1.add(comboDenominaciones);
        
        JButton btnActualizar = new JButton("Actualizar Existencia");
        txtExistencia = new JTextField(5);
        fila1.add(btnActualizar);
        fila1.add(txtExistencia);
        
        // Valor a Devolver
        JPanel fila2 = new JPanel(new FlowLayout());
        fila2.add(new JLabel("Valor a Devolver:"));
        txtValorDevolver = new JTextField(10);
        JButton btnDevolver = new JButton("Devolver");
        fila2.add(txtValorDevolver);
        fila2.add(btnDevolver);

        panelControles.add(fila1);
        panelControles.add(fila2);

        //Tabla
        String[] columnas = {"Cantidad", "Presentacion", "Denominación"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);

        // Registrar existencia en la tabla y en el mapa
        btnActualizar.addActionListener(e -> {
            try {
                int denom = (int) comboDenominaciones.getSelectedItem();
                int cant = Integer.parseInt(txtExistencia.getText());
                String tipo = (denom >= 1000) ? "billete" : "moneda";

                // Actualizar el inventario interno
                inventarioCaja.put(denom, inventarioCaja.getOrDefault(denom, 0) + cant);

                // Agregar a la tabla visualmente
                modeloTabla.addRow(new Object[]{cant, tipo, denom});
                
                txtExistencia.setText("");
                JOptionPane.showMessageDialog(this, "Ingreso registrado.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida.");
            }
        });

        // Calcular devolución y actualizar la tabla con el resultado
        btnDevolver.addActionListener(e -> {
            try {
                int montoADevolver = Integer.parseInt(txtValorDevolver.getText());
                
                modeloTabla.setRowCount(0);
                
                // denominaciones ordenadas de mayor a menor para el algoritmo
                int[] denomsOrdenadas = {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};

                for (int d : denomsOrdenadas) {
                    if (montoADevolver <= 0) break;

                    int disponibles = inventarioCaja.getOrDefault(d, 0);
                    if (disponibles > 0 && montoADevolver >= d) {
                        int cantidadNecesaria = montoADevolver / d;
                        int aEntregar = Math.min(cantidadNecesaria, disponibles);

                        if (aEntregar > 0) {
                            montoADevolver -= (aEntregar * d);
                            inventarioCaja.put(d, disponibles - aEntregar);
                            
                            String tipo = (d >= 1000) ? "billete" : "moneda";
                            modeloTabla.addRow(new Object[]{aEntregar, tipo, d});
                        }
                    }
                }
                if (montoADevolver > 0) {
                    JOptionPane.showMessageDialog(this, "No hay suficiente dinero o denominaciones para completar el cambio. Faltó: " + montoADevolver);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un valor a devolver válido.");
            }
        });

        add(panelControles, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CajaRegistradoraCompleta().setVisible(true));
    }
}