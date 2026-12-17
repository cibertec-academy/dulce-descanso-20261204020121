package dulcedescanso;

import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

// Grupo 3 · Cotizar (menú Ventas › Cotizar)
// La ventana ya está armada: NO se toca la GUI.
public class DlgCotizar extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JLabel lblModelo;
    private JComboBox<String> cboModelo;
    private JLabel lblPresupuesto;
    private JTextField txtPresupuesto;
    private JButton btnCotizar;
    private JButton btnSeparar;
    private JButton btnTabla;
    private JButton btnResumen;
    private JButton btnBorrar;
    private JScrollPane scrollPane;
    private JTextArea textArea;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            DlgCotizar dialog = new DlgCotizar();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the dialog.
     */
    public DlgCotizar() {
        setModal(true);
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(DlgCotizar.class.getResource("/img/cotizar.png")));
        setTitle("Cotizar");
        setBounds(100, 100, 466, 480);
        getContentPane().setLayout(null);

        lblModelo = new JLabel("Modelo");
        lblModelo.setBounds(10, 12, 110, 23);
        getContentPane().add(lblModelo);

        cboModelo = new JComboBox<String>();
        cboModelo.setModel(new DefaultComboBoxModel<String>(new String[] {"Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne"}));
        cboModelo.setBounds(125, 12, 160, 23);
        getContentPane().add(cboModelo);

        lblPresupuesto = new JLabel("Presupuesto");
        lblPresupuesto.setBounds(10, 44, 110, 23);
        getContentPane().add(lblPresupuesto);

        txtPresupuesto = new JTextField();
        txtPresupuesto.setBounds(125, 44, 160, 23);
        getContentPane().add(txtPresupuesto);
        txtPresupuesto.setColumns(10);

        btnCotizar = new JButton("Cotizar");
        btnCotizar.setIcon(new ImageIcon(DlgCotizar.class.getResource("/img/btn_cotizar.png")));
        btnCotizar.addActionListener(this);
        btnCotizar.setBounds(300, 12, 146, 25);
        getContentPane().add(btnCotizar);

        btnSeparar = new JButton("Separar");
        btnSeparar.setIcon(new ImageIcon(DlgCotizar.class.getResource("/img/btn_separar.png")));
        btnSeparar.addActionListener(this);
        btnSeparar.setBounds(300, 42, 146, 25);
        getContentPane().add(btnSeparar);

        btnTabla = new JButton("Tabla");
        btnTabla.setIcon(new ImageIcon(DlgCotizar.class.getResource("/img/btn_tabla.png")));
        btnTabla.addActionListener(this);
        btnTabla.setBounds(300, 72, 146, 25);
        getContentPane().add(btnTabla);

        btnResumen = new JButton("Resumen");
        btnResumen.setIcon(new ImageIcon(DlgCotizar.class.getResource("/img/btn_resumen.png")));
        btnResumen.addActionListener(this);
        btnResumen.setBounds(300, 102, 146, 25);
        getContentPane().add(btnResumen);

        btnBorrar = new JButton("Borrar");
        btnBorrar.setIcon(new ImageIcon(DlgCotizar.class.getResource("/img/btn_borrar.png")));
        btnBorrar.addActionListener(this);
        btnBorrar.setBounds(300, 132, 146, 25);
        getContentPane().add(btnBorrar);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 170, 430, 260);
        getContentPane().add(scrollPane);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        scrollPane.setViewportView(textArea);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCotizar) {
            actionPerformedBtnCotizar(e);
        }
        if (e.getSource() == btnSeparar) {
            actionPerformedBtnSeparar(e);
        }
        if (e.getSource() == btnTabla) {
            actionPerformedBtnTabla(e);
        }
        if (e.getSource() == btnResumen) {
            actionPerformedBtnResumen(e);
        }
        if (e.getSource() == btnBorrar) {
            actionPerformedBtnBorrar(e);
        }
    }

    protected void actionPerformedBtnCotizar(ActionEvent e) {

        // Tarea 1: Cotizar

        // Declaracion de variables
        int indice, cantidad, rpta;
        double presupuesto, precio = 0, importeCompra;
        double porcDesc, descuento, total, sobra;
        String modelo;

        // Entrada de datos
        presupuesto = Double.parseDouble(txtPresupuesto.getText());

        if (presupuesto <= 0) {
            JOptionPane.showMessageDialog(this,
                    "El presupuesto debe ser mayor a 0.");
            return;
        }

        indice = cboModelo.getSelectedIndex();
        modelo = cboModelo.getSelectedItem().toString();

        // Proceso de calculo
        switch (indice) {
            case 0:
                precio = DulceDescanso.precioColchon0;
                break;
            case 1:
                precio = DulceDescanso.precioColchon1;
                break;
            case 2:
                precio = DulceDescanso.precioColchon2;
                break;
            case 3:
                precio = DulceDescanso.precioColchon3;
                break;
            default:
                precio = DulceDescanso.precioColchon4;
                break;
        }

        cantidad = (int) (presupuesto / precio);

        if (cantidad == 0) {
            JOptionPane.showMessageDialog(this,
                    "No alcanza ni para 1 colchón.",
                    "Cotizar",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        importeCompra = cantidad * precio;

        if (cantidad >= 3 && cantidad <= 5) {
            porcDesc = 5;
        } else if (cantidad >= 6) {
            porcDesc = 10;
        } else {
            porcDesc = 0;
        }

        descuento = importeCompra * (porcDesc / 100.0);
        total = importeCompra - descuento;
        sobra = presupuesto - total;

        rpta = JOptionPane.showConfirmDialog(this,
                "¿Guardar la cotización de " + cantidad
                + " " + modelo + " por S/ " + total + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (rpta != JOptionPane.YES_OPTION) {
            return;
        }

        cotizaciones++;
        totalCotizado += total;
        ultimaCotizacionTotal = total;
        ultimaCotizacionModelo = modelo;
        
        // Salida de resultados
        textArea.setText("COTIZACIÓN N° " + cotizaciones + "\n");
        textArea.append("Modelo      : " + modelo + "\n");
        textArea.append(String.format("Presupuesto : S/ %.2f\n", presupuesto));
        textArea.append("Le alcanza  : " + cantidad + " colchones\n");
        textArea.append(String.format("Descuento   : %.0f %%\n", porcDesc));
        textArea.append(String.format("Total       : S/ %.2f\n", total));
        textArea.append(String.format("Le sobra    : S/ %.2f", sobra));
    }

    protected void actionPerformedBtnSeparar(ActionEvent e) {
        // Tarea 2: Separar

        // Declaración de variables
        double total, deposito, saldo;
        String modeloUltimo;

        // Entrada: la separación parte de la última cotización
        if (cotizaciones == 0) {
            JOptionPane.showMessageDialog(this,
                    "Primero cotiza una compra.",
                    "Cotizar", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        total = ultimaCotizacionTotal;
        modeloUltimo = ultimaCotizacionModelo;

        // Proceso: pedir el depósito hasta que alcance el mínimo del 30 %
        deposito = pedirDeposito(total, total * 0.30);
        if (deposito < 0) {
            return;             // Cancelar: no separa nada
        }

        // Salida: registrar la separación y mostrarla
        separaciones++;
        totalSeparado += deposito;
        saldo = total - deposito;
        mostrarSeparacion(modeloUltimo, total, deposito, saldo);
    }

    double pedirDeposito(double total, double minimo) {
        while (true) {
            String texto = JOptionPane.showInputDialog(this,
                    "¿Con cuánto separa?\nTotal: S/ " + soles(total),
                    "Separar", JOptionPane.QUESTION_MESSAGE);
            if (texto == null) {
                return -1;      // Cancelar
            }
            try {
                double pago = Double.parseDouble(texto.trim());
                if (pago >= minimo) {
                    return pago;    // el depósito alcanza
                }
                JOptionPane.showMessageDialog(this,
                        "El depósito mínimo es el 30 %: S/ " + soles(minimo) + ".",
                        "Separar", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ingresa un monto numérico válido.",
                        "Separar", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    String soles(double monto) {
        return String.format(java.util.Locale.ROOT, "%.2f", monto);
    }

    void mostrarSeparacion(String modelo, double total, double deposito, double saldo) {
        textArea.setText("SEPARACIÓN N° " + separaciones + "\n");
        textArea.append("Modelo          : " + modelo + "\n");
        textArea.append("Total a separar : S/ " + soles(total) + "\n");
        textArea.append("Depósito mínimo : S/ " + soles(total * 0.30) + " (30 %)\n");
        textArea.append("Depósito        : S/ " + soles(deposito) + "\n");
        textArea.append("Saldo a pagar   : S/ " + soles(saldo));
    }

    protected void actionPerformedBtnTabla(ActionEvent e) {

        // Tarea 3: Tabla

        // Declaracion de variables
        String respuesta;
        int modelo, cantidad;
        double precio, importe, descuento, total;

        // Solicitar cantidad de unidades
        respuesta = JOptionPane.showInputDialog(
                this,
                "¿Hasta cuántas unidades?",
                "10");

        // Si presiona Cancelar, no hace nada
        if (respuesta == null) {
            return;
        }

        // Convertir la cantidad a entero
        try {
            cantidad = Integer.parseInt(respuesta.trim());
        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Elige de 1 a 20 unidades.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar cantidades menores a 1 o mayores a 20
        if (cantidad < 1 || cantidad > 20) {

            JOptionPane.showMessageDialog(
                    this,
                    "Elige de 1 a 20 unidades.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Obtener modelo seleccionado
        modelo = cboModelo.getSelectedIndex();

        // Obtener precio de las variables globales
        switch (modelo) {
            case 0:
                precio = DulceDescanso.precioColchon0;
                break;
            case 1:
                precio = DulceDescanso.precioColchon1;
                break;
            case 2:
                precio = DulceDescanso.precioColchon2;
                break;
            case 3:
                precio = DulceDescanso.precioColchon3;
                break;
            default:
                precio = DulceDescanso.precioColchon4;
                break;
        }

        // Limpiar el area de resultados
        textArea.setText("");

        // Mostrar encabezado
        textArea.append("Cant.    Total\n");
        textArea.append("------------------------\n");

        // Generar tabla de precios
        for (int i = 1; i <= cantidad; i++) {

            // Calcular importe
            importe = precio * i;

            // Calcular descuento
            if (i <= 2) {
                descuento = 0;
            } else if (i <= 5) {
                descuento = importe * 0.05;
            } else {
                descuento = importe * 0.10;
            }

            // Calcular total a pagar
            total = importe - descuento;

            // Mostrar resultados
            textArea.append(String.format(
                    java.util.Locale.US,
                    "%4d     S/ %.2f%n", i, total));
        }
    }

    protected void actionPerformedBtnResumen(ActionEvent e) {
        
    	// Tarea 4: Resumen
    	
    	// Declaración de variables
        
    	double promedio;
        double precioSuavestar;
        double precioSpringwall;
        double precioParaiso;
        double precioDrimer;
        double precioCisne;

        // Proceso de cálculo
        
        if (cotizaciones == 0) {
            JOptionPane.showMessageDialog(this, "Aún no hay cotizaciones.");
            return;
        }

        promedio = totalCotizado / cotizaciones;

        precioSuavestar = DulceDescanso.precioColchon0 * 0.90;
        precioSpringwall = DulceDescanso.precioColchon1 * 0.90;
        precioParaiso = DulceDescanso.precioColchon2 * 0.90;
        precioDrimer = DulceDescanso.precioColchon3 * 0.90;
        precioCisne = DulceDescanso.precioColchon4 * 0.90;

        // Salida de resultados
        
        textArea.setText("RESUMEN DE COTIZACIONES\n");
        textArea.append("Cotizaciones : " + cotizaciones + "\n");
        textArea.append(String.format("Cotizado     : S/ %.2f\n", totalCotizado));
        textArea.append(String.format("Promedio     : S/ %.2f\n", promedio));
        textArea.append("Precio con 10 %:\n");
        textArea.append(String.format("  Suavestar  S/ %.2f\n", precioSuavestar));
        textArea.append(String.format("  Springwall S/ %.2f\n", precioSpringwall));
        textArea.append(String.format("  Paraiso    S/ %.2f\n", precioParaiso));
        textArea.append(String.format("  Drimer     S/ %.2f\n", precioDrimer));
        textArea.append(String.format("  Cisne      S/ %.2f\n", precioCisne));
    	
    }

    protected void actionPerformedBtnBorrar(ActionEvent e) {
        cboModelo.setSelectedIndex(0);
        txtPresupuesto.setText("");
        textArea.setText("");
        cboModelo.requestFocus();
    }

    // Variables globales de Cotizar (Grupo03)
    static int cotizaciones = 0;
    static double totalCotizado = 0;
    static double ultimaCotizacionTotal = 0;

    // Variables globales de Separar (Grupo03)
    static int separaciones = 0;
    static double totalSeparado = 0;

    // Modelo de la última cotización (lo llena el botón Cotizar)
    static String ultimaCotizacionModelo = "";
}