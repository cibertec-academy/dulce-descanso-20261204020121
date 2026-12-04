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

// Grupo 4 · Apartado  (menú Ventas › Apartado)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgApartado extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblAdelanto;
	private JTextField txtAdelanto;
	private JLabel lblAbonoSemanal;
	private JTextField txtAbonoSemanal;
	private JButton btnApartar;
	private JButton btnAbonar;
	private JButton btnPlan;
	private JButton btnResumen;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgApartado dialog = new DlgApartado();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgApartado() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgApartado.class.getResource("/img/apartado.png")));
		setTitle("Apartado");
		setBounds(100, 100, 466, 480);
		getContentPane().setLayout(null);

		lblModelo = new JLabel("Modelo");
		lblModelo.setBounds(10, 12, 110, 23);
		getContentPane().add(lblModelo);

		cboModelo = new JComboBox<String>();
		cboModelo.setModel(new DefaultComboBoxModel<String>(new String[] {"Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne"}));
		cboModelo.setBounds(125, 12, 160, 23);
		getContentPane().add(cboModelo);

		lblAdelanto = new JLabel("Adelanto");
		lblAdelanto.setBounds(10, 44, 110, 23);
		getContentPane().add(lblAdelanto);

		txtAdelanto = new JTextField();
		txtAdelanto.setBounds(125, 44, 160, 23);
		getContentPane().add(txtAdelanto);
		txtAdelanto.setColumns(10);

		lblAbonoSemanal = new JLabel("Abono semanal");
		lblAbonoSemanal.setBounds(10, 76, 110, 23);
		getContentPane().add(lblAbonoSemanal);

		txtAbonoSemanal = new JTextField();
		txtAbonoSemanal.setBounds(125, 76, 160, 23);
		getContentPane().add(txtAbonoSemanal);
		txtAbonoSemanal.setColumns(10);

		btnApartar = new JButton("Apartar");
		btnApartar.addActionListener(this);
		btnApartar.setBounds(325, 12, 115, 23);
		getContentPane().add(btnApartar);

		btnAbonar = new JButton("Abonar");
		btnAbonar.addActionListener(this);
		btnAbonar.setBounds(325, 42, 115, 23);
		getContentPane().add(btnAbonar);

		btnPlan = new JButton("Plan");
		btnPlan.addActionListener(this);
		btnPlan.setBounds(325, 72, 115, 23);
		getContentPane().add(btnPlan);

		btnResumen = new JButton("Resumen");
		btnResumen.addActionListener(this);
		btnResumen.setBounds(325, 102, 115, 23);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/borrar.png")));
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
		if (e.getSource() == btnApartar) {
			actionPerformedBtnApartar(e);
		}
		if (e.getSource() == btnAbonar) {
			actionPerformedBtnAbonar(e);
		}
		if (e.getSource() == btnPlan) {
			actionPerformedBtnPlan(e);
		}
		if (e.getSource() == btnResumen) {
			actionPerformedBtnResumen(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnApartar(ActionEvent e) {
		// Tarea 1: Apartar — lo programa el grupo
	}

	protected void actionPerformedBtnAbonar(ActionEvent e) {
		// Tarea 2: Abonar — lo programa el grupo
	}

	protected void actionPerformedBtnPlan(ActionEvent e) {
		// Tarea 3: Plan — lo programa el grupo
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtAdelanto.setText("");
		txtAbonoSemanal.setText("");
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
