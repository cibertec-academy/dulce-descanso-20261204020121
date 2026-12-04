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

// Grupo 9 · Reponer stock  (menú Mantenimiento › Reponer stock)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgReponer extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JButton btnRevisar;
	private JButton btnPedir;
	private JButton btnRecibir;
	private JButton btnResumen;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgReponer dialog = new DlgReponer();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgReponer() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgReponer.class.getResource("/img/reponer.png")));
		setTitle("Reponer stock");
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

		btnRevisar = new JButton("Revisar");
		btnRevisar.setIcon(new ImageIcon(DlgReponer.class.getResource("/img/btn_revisar.png")));
		btnRevisar.addActionListener(this);
		btnRevisar.setBounds(300, 12, 146, 25);
		getContentPane().add(btnRevisar);

		btnPedir = new JButton("Pedir");
		btnPedir.setIcon(new ImageIcon(DlgReponer.class.getResource("/img/btn_pedir.png")));
		btnPedir.addActionListener(this);
		btnPedir.setBounds(300, 42, 146, 25);
		getContentPane().add(btnPedir);

		btnRecibir = new JButton("Recibir");
		btnRecibir.setIcon(new ImageIcon(DlgReponer.class.getResource("/img/btn_recibir.png")));
		btnRecibir.addActionListener(this);
		btnRecibir.setBounds(300, 72, 146, 25);
		getContentPane().add(btnRecibir);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgReponer.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgReponer.class.getResource("/img/btn_borrar.png")));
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
		if (e.getSource() == btnRevisar) {
			actionPerformedBtnRevisar(e);
		}
		if (e.getSource() == btnPedir) {
			actionPerformedBtnPedir(e);
		}
		if (e.getSource() == btnRecibir) {
			actionPerformedBtnRecibir(e);
		}
		if (e.getSource() == btnResumen) {
			actionPerformedBtnResumen(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnRevisar(ActionEvent e) {
		// Tarea 1: Revisar — lo programa el grupo
	}

	protected void actionPerformedBtnPedir(ActionEvent e) {
		// Tarea 2: Pedir — lo programa el grupo
	}

	protected void actionPerformedBtnRecibir(ActionEvent e) {
		// Tarea 3: Recibir — lo programa el grupo
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
