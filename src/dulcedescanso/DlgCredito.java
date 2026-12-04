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
		cboModelo.setModel(new DefaultComboBoxModel<String>(new String[] {"Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne"}));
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
		cboCuotas.setModel(new DefaultComboBoxModel<String>(new String[] {"3", "6", "12"}));
		cboCuotas.setBounds(125, 76, 160, 23);
		getContentPane().add(cboCuotas);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(325, 12, 115, 23);
		getContentPane().add(btnRegistrar);

		btnCronograma = new JButton("Cronograma");
		btnCronograma.addActionListener(this);
		btnCronograma.setBounds(325, 42, 115, 23);
		getContentPane().add(btnCronograma);

		btnPagarCuota = new JButton("Pagar cuota");
		btnPagarCuota.addActionListener(this);
		btnPagarCuota.setBounds(325, 72, 115, 23);
		getContentPane().add(btnPagarCuota);

		btnResumen = new JButton("Resumen");
		btnResumen.addActionListener(this);
		btnResumen.setBounds(325, 102, 115, 23);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgCredito.class.getResource("/img/borrar.png")));
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(325, 132, 115, 23);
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

	protected void actionPerformedBtnRegistrar(ActionEvent e) {
		// Tarea 1: Registrar — lo programa el grupo
	}

	protected void actionPerformedBtnCronograma(ActionEvent e) {
		// Tarea 2: Cronograma — lo programa el grupo
	}

	protected void actionPerformedBtnPagarCuota(ActionEvent e) {
		// Tarea 3: Pagar cuota — lo programa el grupo
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		cboCuotas.setSelectedIndex(0);
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
