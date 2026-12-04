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

// Grupo 5 · Delivery  (menú Servicios › Delivery)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgDelivery extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JLabel lblZona;
	private JComboBox<String> cboZona;
	private JButton btnPedir;
	private JButton btnProgramar;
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
			DlgDelivery dialog = new DlgDelivery();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgDelivery() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgDelivery.class.getResource("/img/delivery.png")));
		setTitle("Delivery");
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

		lblZona = new JLabel("Zona");
		lblZona.setBounds(10, 76, 110, 23);
		getContentPane().add(lblZona);

		cboZona = new JComboBox<String>();
		cboZona.setModel(new DefaultComboBoxModel<String>(new String[] {"Cercado", "Norte", "Sur", "Este"}));
		cboZona.setBounds(125, 76, 160, 23);
		getContentPane().add(cboZona);

		btnPedir = new JButton("Pedir");
		btnPedir.setIcon(new ImageIcon(DlgDelivery.class.getResource("/img/btn_pedir.png")));
		btnPedir.addActionListener(this);
		btnPedir.setBounds(300, 12, 146, 25);
		getContentPane().add(btnPedir);

		btnProgramar = new JButton("Programar");
		btnProgramar.setIcon(new ImageIcon(DlgDelivery.class.getResource("/img/btn_programar.png")));
		btnProgramar.addActionListener(this);
		btnProgramar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnProgramar);

		btnTabla = new JButton("Tabla");
		btnTabla.setIcon(new ImageIcon(DlgDelivery.class.getResource("/img/btn_tabla.png")));
		btnTabla.addActionListener(this);
		btnTabla.setBounds(300, 72, 146, 25);
		getContentPane().add(btnTabla);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgDelivery.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgDelivery.class.getResource("/img/btn_borrar.png")));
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
		if (e.getSource() == btnPedir) {
			actionPerformedBtnPedir(e);
		}
		if (e.getSource() == btnProgramar) {
			actionPerformedBtnProgramar(e);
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

	protected void actionPerformedBtnPedir(ActionEvent e) {
		// Tarea 1: Pedir — lo programa el grupo
	}

	protected void actionPerformedBtnProgramar(ActionEvent e) {
		// Tarea 2: Programar — lo programa el grupo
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
		cboZona.setSelectedIndex(0);
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
