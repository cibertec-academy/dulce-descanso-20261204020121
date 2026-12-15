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

// Grupo 2 · Venta a crédito  (menú Ventas › Venta a crédito)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.

public class DlgCredito extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JLabel lblCuotas;
	private JComboBox<String> cboCuotas;
	private JButton btnRegistrar;
	private JButton btnCronograma;
	private JButton btnPagarCuota;
	private JButton btnResumen;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgCredito dialog = new DlgCredito();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgCredito() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgCredito.class.getResource("/img/credito.png")));
		setTitle("Venta a crédito");
		setBounds(100, 100, 466, 480);
		getContentPane().setLayout(null);

		lblModelo = new JLabel("Modelo");
		lblModelo.setBounds(10, 12, 110, 23);
		getContentPane().add(lblModelo);

		cboModelo = new JComboBox<String>();
		cboModelo.setModel(new DefaultComboBoxModel<String>(
				new String[] { "Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne" }));
		cboModelo.setBounds(125, 12, 160, 23);
		getContentPane().add(cboModelo);

		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(10, 44, 110, 23);
		getContentPane().add(lblCantidad);

		txtCantidad = new JTextField();
		txtCantidad.setBounds(125, 44, 160, 23);
		getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);

		lblCuotas = new JLabel("Cuotas");
		lblCuotas.setBounds(10, 76, 110, 23);
		getContentPane().add(lblCuotas);

		cboCuotas = new JComboBox<String>();
		cboCuotas.setModel(new DefaultComboBoxModel<String>(new String[] { "3", "6", "12" }));
		cboCuotas.setBounds(125, 76, 160, 23);
		getContentPane().add(cboCuotas);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/btn_registrar.png")));
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(300, 12, 146, 25);
		getContentPane().add(btnRegistrar);

		btnCronograma = new JButton("Cronograma");
		btnCronograma.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/btn_cronograma.png")));
		btnCronograma.addActionListener(this);
		btnCronograma.setBounds(300, 42, 146, 25);
		getContentPane().add(btnCronograma);

		btnPagarCuota = new JButton("Pagar cuota");
		btnPagarCuota.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/btn_pagarcuota.png")));
		btnPagarCuota.addActionListener(this);
		btnPagarCuota.setBounds(300, 72, 146, 25);
		getContentPane().add(btnPagarCuota);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/btn_borrar.png")));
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
		if (e.getSource() == btnRegistrar) {
			actionPerformedBtnRegistrar(e);
		}
		if (e.getSource() == btnCronograma) {
			actionPerformedBtnCronograma(e);
		}
		if (e.getSource() == btnPagarCuota) {
			actionPerformedBtnPagarCuota(e);
		}
		if (e.getSource() == btnResumen) {
			actionPerformedBtnResumen(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	// DECLARACION DE VARIABLES.

	int modelo, cantidad, cuotas;
	double precio, interes, total, cuota;
	String nombreModelo;

	double importeTotalFinanciado = 0;
	double cuotaUltimoCredito = 0;
	int cuotasPorPagar = 0;

	protected void actionPerformedBtnRegistrar(ActionEvent e) {

		// ENTRADO DE DATOS.

		ingresarDatos();

		// PROCESO DE CALCULO.

		calcularPrecioEInteres();
		calcularImportes();

		// SALIDA DE RESULTADOS.

		confirmarYRegistrar();
	}

	void ingresarDatos() {

		try {
			modelo = cboModelo.getSelectedIndex();
			nombreModelo = cboModelo.getSelectedItem() != null ? cboModelo.getSelectedItem().toString() : "";

			cantidad = Integer.parseInt(txtCantidad.getText().trim());
			if (cantidad <= 0) {
				mostrarError("La cantidad debe ser mayor que 0.");
				txtCantidad.requestFocus();
				return;
			}

			cuotas = Integer.parseInt(cboCuotas.getSelectedItem().toString().trim());
			return;
		} catch (NumberFormatException ex) {
			mostrarError("Ingrese una cantidad numérica válida.");
			txtCantidad.requestFocus();
			return;
		}
	}

	void mostrarError(String mensajeError) {
		JOptionPane.showMessageDialog(this, mensajeError, "Error", JOptionPane.ERROR_MESSAGE);
	}

	void calcularPrecioEInteres() {
		switch (modelo) {
		case 0:
			precio = 679.00;
			interes = 8;
			break;
		case 1:
			precio = 850.00;
			interes = 10;
			break;
		case 2:
			precio = 1100.00;
			interes = 12;
			break;
		default: //
			precio = 1400.00;
			interes = 15;
			break;
		}
	}

	void calcularImportes() {

		total = precio * cantidad;
		total = total + (total * interes / 100.0);
		cuota = total / cuotas;
	}

	void confirmarYRegistrar() {

		String mensaje = String.format("¿Registrar el crédito de S/ %.2f en %d cuotas?", total, cuotas);
		Object[] opciones = { "Sí", "No" };

		int respuesta = JOptionPane.showOptionDialog(this, mensaje, "Confirmar crédito", JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

		if (respuesta == 0) {
			importeTotalFinanciado += total;
			cuotaUltimoCredito = cuota;
			cuotasPorPagar = cuotas;

			mostrarResultados();
		} else if (respuesta == 0) {
			return;
		} else {
			return;
		}
	}

	void mostrarResultados() {

		textArea.setText("CRÉDITO\n");
		textArea.append("Modelo   : " + nombreModelo + "\n");
		textArea.append("Cantidad : " + cantidad + "\n");
		textArea.append("Precio   : S/ " + String.format("%.2f", precio) + "\n");
		textArea.append("Interés  : " + String.format("%.0f", interes) + " %\n");
		textArea.append("Total    : S/ " + String.format("%.2f", total) + "\n");
		textArea.append("Cuotas   : " + cuotas + " de S/ " + String.format("%.2f", cuota));
	}

	protected void actionPerformedBtnCronograma(ActionEvent e) {

		// Declaracion de variables
		double deudaTotal, deudaActual;
		double pago;

		// Verificar si existen cuotas pendientes
		if (cuotasPorPagar == 0) {

			JOptionPane.showMessageDialog(this, "No hay cuotas por pagar.", "Cronograma",
					JOptionPane.INFORMATION_MESSAGE);

			return;
		}

		// Calcular deuda total
		deudaTotal = cuotaUltimoCredito * cuotasPorPagar;

		// Inicializar deuda actual
		deudaActual = deudaTotal;

		// Obtener importe de cada cuota
		pago = cuotaUltimoCredito;

		// Mostrar encabezado
		textArea.setText("CRONOGRAMA DE PAGOS\n\n");

		textArea.append("----------------------------------\n");

		textArea.append("Cuota    Pago       Debe\n");

		textArea.append("----------------------------------\n");

		// Recorrer todas las cuotas
		for (int i = 1; i <= cuotasPorPagar; i++) {

			deudaActual = deudaActual - pago;

			if (i == cuotasPorPagar) {
				deudaActual = 0;
			}

			// Imprimir cada fila del cronograma
			textArea.append(i + "       S/ " + pago + "       S/ " + deudaActual + "\n");

		}

	}

	protected void actionPerformedBtnPagarCuota(ActionEvent e) {
		// Declaración de variables

		int cuotasPagar;
		double importe, debeAun;

		// Validar si hay cuotas por pagar

		if (cuotasPorPagar == 0) {
			JOptionPane.showMessageDialog(this, "No hay cuotas por pagar.", "Pagar cuota",
					JOptionPane.INFORMATION_MESSAGE);
		} else {

			// Entrada de datos

			cuotasPagar = pedirCuotasPagar();
			if (cuotasPagar > 0) {

				// Proceso de cálculo
				cuotasPorPagar = cuotasPorPagar - cuotasPagar;
				importe = calcularImportePago(cuotasPagar, cuotaUltimoCredito);
				debeAun = calcularDeudaPendiente(cuotasPorPagar, cuotaUltimoCredito);

				// Salida de resultados
				mostrarPagoCuotas(cuotasPagar, importe, cuotasPorPagar, debeAun);
			}
		}
	}

	int pedirCuotasPagar() {
		int cantidad = 0;
		String texto;

		do {
			texto = JOptionPane.showInputDialog(this, "¿Cuántas cuotas paga?\n(quedan " + cuotasPorPagar + ")",
					"Pagar cuota", JOptionPane.QUESTION_MESSAGE);
			if (texto == null) {
				return 0;
			}
			cantidad = Integer.parseInt(texto);
			if (cantidad <= 0 || cantidad > cuotasPorPagar) {
				JOptionPane.showMessageDialog(this, "Solo quedan " + cuotasPorPagar + " cuotas.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
			}
		} while (cantidad <= 0 || cantidad > cuotasPorPagar);

		return cantidad;
	}

	double calcularImportePago(int cuotasPagar, double cuota) {
		return cuotasPagar * cuota;
	}

	double calcularDeudaPendiente(int cuotasFaltan, double cuota) {
		return cuotasFaltan * cuota;
	}

	void mostrarPagoCuotas(int cuotasPagar, double importe, int cuotasFaltan, double debeAun) {
		textArea.setText("PAGO DE CUOTAS\n");
		textArea.append("Paga hoy  : " + cuotasPagar + " cuotas\n");
		textArea.append("Importe   : S/ " + importe + "\n");
		textArea.append("Le faltan : " + cuotasFaltan + " cuotas\n");
		textArea.append("Debe aún  : S/ " + debeAun);
	}

	// 1. DECLARA ESTAS VARIABLES GLOBALES ^

	private double importetotalFinanciado = 733.32;
	private int cuotasporPagar = 4;
	private double cuotaultimoCredito = 122;

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
		if (importetotalFinanciado == 0) {
			textArea.setText("Aún no hay créditos.");
			return;
		}

		// 2 Calcular cuánto le deben del último crédito
		double saldoPendiente = cuotasporPagar * cuotaultimoCredito;

		// 3 Leer el modelo y la cantidad actual de la ventana
		int indiceModelo = cboModelo.getSelectedIndex();
		String nombreModelo = cboModelo.getSelectedItem().toString();
		int cantidad = Integer.parseInt(txtCantidad.getText());

		// Obtener precio base según el modelo (ajusta los nombres si en tu clase son
		// distintos)
		double precioBase = 0;
		switch (indiceModelo) {
		case 0:
			precioBase = 499.00;
			break;
		case 1:
			precioBase = 679.00;
			break;
		case 2:
			precioBase = 549.00;
			break;
		default:
			precioBase = 429.00;
			break;
		}

		double subtotal = precioBase * cantidad;

		// 4 Simular totales y cuotas para 3, 6 y 12 meses

		double total3 = subtotal * 1.05;
		double cuota3 = total3 / 3;

		double total6 = subtotal * 1.08;
		double cuota6 = total6 / 6;

		double total12 = subtotal * 1.15;
		double cuota12 = total12 / 12;

		// 5 Imprimir el reporte con el formato exacto de la guía
		String reporte = "RESUMEN DE CREDITOS\n";
		reporte += String.format("Financiado : S/ %.2f\n", importetotalFinanciado);
		reporte += String.format("Le deben   : %d cuotas = S/ %.2f\n", cuotasporPagar, saldoPendiente);
		reporte += String.format("%s x %d:\n", nombreModelo, cantidad);
		reporte += String.format("  3 cuotas: S/ %.2f (cuota S/ %.2f)\n", total3, cuota3);
		reporte += String.format("  6 cuotas: S/ %.2f (cuota S/ %.2f)\n", total6, cuota6);
		reporte += String.format("  12 cuotas: S/ %.2f (cuota S/ %.2f)", total12, cuota12);

		textArea.setText(reporte);

	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		cboCuotas.setSelectedIndex(0);
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
