import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    JComboBox<String> cmbDenominacion;
    private JTextField txtCantidad;
    private JTextField txtActualizar;
    private JTextField txtDevolver;
    private JTable tblDistribucion;
    private JList<String> lstMuestra;

    private int[] denominaciones = {100000, 50000, 20000, 10000,5000, 2000, 1000, 500, 200, 100, 50};
    private int[] existencias = new int[denominaciones.length];
    private String[] encabezados = new String[]{"Denominación", "Presentación", "Existencia", "Cantidad Usada"};

    public FrmDevuelta() {
        setSize(700, 550);
        setTitle("Sistema de Devolución");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominación:");
        lblDenominacion.setBounds(10, 10, 100, 25);
        getContentPane().add(lblDenominacion);

        cmbDenominacion = new JComboBox<>();
        for (int denom : denominaciones) {
            cmbDenominacion.addItem(String.valueOf(denom));
        }
        cmbDenominacion.setBounds(120, 10, 100, 25);
        getContentPane().add(cmbDenominacion);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(10, 50, 100, 25);
        getContentPane().add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(120, 50, 100, 25);
        getContentPane().add(txtCantidad);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(230, 50, 100, 25);
        btnIngresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                ingresarCantidad();
            }
        });
        getContentPane().add(btnIngresar);

        JLabel lblActualizar = new JLabel("Actualizar Existencia:");
        lblActualizar.setBounds(10, 90, 120, 25);
        getContentPane().add(lblActualizar);

        txtActualizar = new JTextField();
        txtActualizar.setBounds(140, 90, 100, 25);
        getContentPane().add(txtActualizar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(250, 90, 100, 25);
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                actualizarExistencia();
            }
        });
        getContentPane().add(btnActualizar);

        JLabel lblDevolver = new JLabel("Valor a Devolver:");
        lblDevolver.setBounds(10, 130, 120, 25);
        getContentPane().add(lblDevolver);

        txtDevolver = new JTextField();
        txtDevolver.setBounds(140, 130, 100, 25);
        getContentPane().add(txtDevolver);

        JButton btnDevolver = new JButton("Devolver");
        btnDevolver.setBounds(250, 130, 100, 25);
        btnDevolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                calcularDevolucion();
            }
        });
        getContentPane().add(btnDevolver);

        lstMuestra = new JList<>();
        JScrollPane spMuestra = new JScrollPane(lstMuestra);
        spMuestra.setBounds(10, 170, 200, 150);
        getContentPane().add(spMuestra);

        tblDistribucion = new JTable();
        JScrollPane spTabla = new JScrollPane(tblDistribucion);
        spTabla.setBounds(220, 170, 450, 150);
        getContentPane().add(spTabla);

        setVisible(true);
    }

    private void ingresarCantidad() {
        int index = cmbDenominacion.getSelectedIndex();
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText());
            existencias[index] = cantidad;
            JOptionPane.showMessageDialog(this, "Cantidad ingresada correctamente.");
            txtCantidad.setText("");
            mostrarMuestra();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
        }
    }

    private void actualizarExistencia() {
        int index = cmbDenominacion.getSelectedIndex();
        try {
            int cantidad = Integer.parseInt(txtActualizar.getText());
            existencias[index] = cantidad;
            JOptionPane.showMessageDialog(this, "Existencia actualizada correctamente.");
            mostrarMuestra();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
        }
    }

    private void mostrarMuestra() {
        String[] datos = new String[denominaciones.length];
        for (int i = 0; i < denominaciones.length; i++) {
            datos[i] = denominaciones[i] + " - " + existencias[i];
        }
        lstMuestra.setListData(datos);
    }

    private String obtenerPresentacion(int denominacion) {
        if (denominacion >= 1000) {
            return "Billete";
        } else {
            return "Moneda";
        }
    }

    private void calcularDevolucion() {
        try {
            
            int monto = Integer.parseInt(txtDevolver.getText());
            int[] usadas = new int[denominaciones.length]; 
            int montoRestante = monto; 
    
            
            for (int i = 0; i < denominaciones.length; i++) {
                
                if (montoRestante >= denominaciones[i] && existencias[i] > 0) {
                    
                    int cantidad = Math.min(montoRestante / denominaciones[i], existencias[i]);
                    usadas[i] = cantidad; 
                    montoRestante -= cantidad * denominaciones[i];
                }
            }
    
            
            if (montoRestante == 0) {
                
                String[][] datosTabla = new String[denominaciones.length][4];
                for (int i = 0; i < denominaciones.length; i++) {
                    datosTabla[i][0] = String.valueOf(denominaciones[i]); 
                    datosTabla[i][1] = obtenerPresentacion(denominaciones[i]);
                    datosTabla[i][2] = String.valueOf(existencias[i]);   
                    datosTabla[i][3] = String.valueOf(usadas[i]);        
                }
                
                DefaultTableModel dtm = new DefaultTableModel(datosTabla, encabezados);
                tblDistribucion.setModel(dtm);

                // Mostrar mensaje detallado de la devolución
                StringBuilder mensaje = new StringBuilder("La devuelta se compone de:\n");
                for (int i = 0; i < denominaciones.length; i++) {
                    if (usadas[i] > 0) {
                        String presentacion = obtenerPresentacion(denominaciones[i]);
                        if (usadas[i] == 1) {
                            mensaje.append("1 ").append(presentacion.toLowerCase()).append(" de $ ").append(denominaciones[i]).append("\n");
                        } else {
                            mensaje.append(usadas[i]).append(" ").append(presentacion.toLowerCase()).append("s de $ ").append(denominaciones[i]).append("\n");
                        }
                    }
                }
                JOptionPane.showMessageDialog(this, mensaje.toString());
                
            } else {
            
                JOptionPane.showMessageDialog(this, "No se puede dar el cambio exacto con las denominaciones disponibles.");
            }
        } catch (NumberFormatException e) {
            
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
        }
    }

    public static void main(String[] args) {
        new FrmDevuelta();
    }
}
