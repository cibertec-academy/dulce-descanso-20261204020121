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

// Grupo 8 · Modificar y reajustar  (menú Mantenimiento › Modificar y reajustar)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgModificar extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblPrecio;
	private JTextField txtPrecio;
	private JLabel lblGarantia;
	private JTextField txtGarantia;
	private JButton btnMostrar;
	private JButton btnGrabar;
	private JButton btnReajustar;
	private JButton btnListado;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgModificar dialog = new DlgModificar();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgModificar() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgModificar.class.getResource("/img/modificar.png")));
		setTitle("Modificar y reajustar");
		setBounds(100, 100, 466, 480);
		getContentPane().setLayout(null);

		lblModelo = new JLabel("Modelo");
		lblModelo.setBounds(10, 12, 110, 23);
		getContentPane().add(lblModelo);

		cboModelo = new JComboBox<String>();
		cboModelo.setModel(new DefaultComboBoxModel<String>(new String[] {"Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne"}));
		cboModelo.setBounds(125, 12, 160, 23);
		getContentPane().add(cboModelo);

		lblPrecio = new JLabel("Precio");
		lblPrecio.setBounds(10, 44, 110, 23);
		getContentPane().add(lblPrecio);

		txtPrecio = new JTextField();
		txtPrecio.setBounds(125, 44, 160, 23);
		getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);

		lblGarantia = new JLabel("Garantía");
		lblGarantia.setBounds(10, 76, 110, 23);
		getContentPane().add(lblGarantia);

		txtGarantia = new JTextField();
		txtGarantia.setBounds(125, 76, 160, 23);
		getContentPane().add(txtGarantia);
		txtGarantia.setColumns(10);

		btnMostrar = new JButton("Mostrar");
		btnMostrar.setIcon(new ImageIcon(DlgModificar.class.getResource("/img/btn_mostrar.png")));
		btnMostrar.addActionListener(this);
		btnMostrar.setBounds(300, 12, 146, 25);
		getContentPane().add(btnMostrar);

		btnGrabar = new JButton("Grabar");
		btnGrabar.setIcon(new ImageIcon(DlgModificar.class.getResource("/img/btn_grabar.png")));
		btnGrabar.addActionListener(this);
		btnGrabar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnGrabar);

		btnReajustar = new JButton("Reajustar");
		btnReajustar.setIcon(new ImageIcon(DlgModificar.class.getResource("/img/btn_reajustar.png")));
		btnReajustar.addActionListener(this);
		btnReajustar.setBounds(300, 72, 146, 25);
		getContentPane().add(btnReajustar);

		btnListado = new JButton("Listado");
		btnListado.setIcon(new ImageIcon(DlgModificar.class.getResource("/img/btn_listado.png")));
		btnListado.addActionListener(this);
		btnListado.setBounds(300, 102, 146, 25);
		getContentPane().add(btnListado);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgModificar.class.getResource("/img/btn_borrar.png")));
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
		if (e.getSource() == btnMostrar) {
			actionPerformedBtnMostrar(e);
		}
		if (e.getSource() == btnGrabar) {
			actionPerformedBtnGrabar(e);
		}
		if (e.getSource() == btnReajustar) {
			actionPerformedBtnReajustar(e);
		}
		if (e.getSource() == btnListado) {
			actionPerformedBtnListado(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnMostrar(ActionEvent e) {
		// Tarea 1: Mostrar — lo programa el grupo
	}

	protected void actionPerformedBtnGrabar(ActionEvent e) {
		// Tarea 2: Grabar — lo programa el grupo
	}

	protected void actionPerformedBtnReajustar(ActionEvent e) {
		// Tarea 3: Reajustar — lo programa el grupo
	}

	protected void actionPerformedBtnListado(ActionEvent e) {
		// Tarea 4: Listado — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtPrecio.setText("");
		txtGarantia.setText("");
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
