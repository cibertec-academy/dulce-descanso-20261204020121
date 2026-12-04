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

// Grupo 6 · Devoluciones  (menú Servicios › Devoluciones)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgDevolucion extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JLabel lblDias;
	private JTextField txtDias;
	private JLabel lblMotivo;
	private JComboBox<String> cboMotivo;
	private JButton btnDevolver;
	private JButton btnReembolsar;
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
			DlgDevolucion dialog = new DlgDevolucion();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgDevolucion() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgDevolucion.class.getResource("/img/devolucion.png")));
		setTitle("Devoluciones");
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

		lblDias = new JLabel("Días");
		lblDias.setBounds(10, 76, 110, 23);
		getContentPane().add(lblDias);

		txtDias = new JTextField();
		txtDias.setBounds(125, 76, 160, 23);
		getContentPane().add(txtDias);
		txtDias.setColumns(10);

		lblMotivo = new JLabel("Motivo");
		lblMotivo.setBounds(10, 108, 110, 23);
		getContentPane().add(lblMotivo);

		cboMotivo = new JComboBox<String>();
		cboMotivo.setModel(new DefaultComboBoxModel<String>(new String[] {"Fallado", "No le gustó", "Talla equivocada"}));
		cboMotivo.setBounds(125, 108, 160, 23);
		getContentPane().add(cboMotivo);

		btnDevolver = new JButton("Devolver");
		btnDevolver.addActionListener(this);
		btnDevolver.setBounds(325, 12, 115, 23);
		getContentPane().add(btnDevolver);

		btnReembolsar = new JButton("Reembolsar");
		btnReembolsar.addActionListener(this);
		btnReembolsar.setBounds(325, 42, 115, 23);
		getContentPane().add(btnReembolsar);

		btnTabla = new JButton("Tabla");
		btnTabla.addActionListener(this);
		btnTabla.setBounds(325, 72, 115, 23);
		getContentPane().add(btnTabla);

		btnResumen = new JButton("Resumen");
		btnResumen.addActionListener(this);
		btnResumen.setBounds(325, 102, 115, 23);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/borrar.png")));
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
		if (e.getSource() == btnDevolver) {
			actionPerformedBtnDevolver(e);
		}
		if (e.getSource() == btnReembolsar) {
			actionPerformedBtnReembolsar(e);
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

	protected void actionPerformedBtnDevolver(ActionEvent e) {
		// Tarea 1: Devolver — lo programa el grupo
	}

	protected void actionPerformedBtnReembolsar(ActionEvent e) {
		// Tarea 2: Reembolsar — lo programa el grupo
	}

	protected void actionPerformedBtnTabla(ActionEvent e) {
		// Tarea 3: Tabla — lo programa el grupo
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		txtDias.setText("");
		cboMotivo.setSelectedIndex(0);
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
