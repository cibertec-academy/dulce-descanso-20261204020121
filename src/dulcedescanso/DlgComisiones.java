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

// Grupo 10 · Comisiones  (menú Personal › Comisiones)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgComisiones extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblVendedor;
	private JComboBox<String> cboVendedor;
	private JLabel lblVentasMes;
	private JTextField txtVentasMes;
	private JButton btnCalcular;
	private JButton btnPagar;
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
			DlgComisiones dialog = new DlgComisiones();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgComisiones() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgComisiones.class.getResource("/img/comisiones.png")));
		setTitle("Comisiones");
		setBounds(100, 100, 466, 480);
		getContentPane().setLayout(null);

		lblVendedor = new JLabel("Vendedor");
		lblVendedor.setBounds(10, 12, 110, 23);
		getContentPane().add(lblVendedor);

		cboVendedor = new JComboBox<String>();
		cboVendedor.setModel(new DefaultComboBoxModel<String>(new String[] {"Ana", "Luis", "Carla", "Pedro"}));
		cboVendedor.setBounds(125, 12, 160, 23);
		getContentPane().add(cboVendedor);

		lblVentasMes = new JLabel("Ventas del mes");
		lblVentasMes.setBounds(10, 44, 110, 23);
		getContentPane().add(lblVentasMes);

		txtVentasMes = new JTextField();
		txtVentasMes.setBounds(125, 44, 160, 23);
		getContentPane().add(txtVentasMes);
		txtVentasMes.setColumns(10);

		btnCalcular = new JButton("Calcular");
		btnCalcular.setIcon(new ImageIcon(DlgComisiones.class.getResource("/img/btn_calcular.png")));
		btnCalcular.addActionListener(this);
		btnCalcular.setBounds(300, 12, 146, 25);
		getContentPane().add(btnCalcular);

		btnPagar = new JButton("Pagar");
		btnPagar.setIcon(new ImageIcon(DlgComisiones.class.getResource("/img/btn_pagar.png")));
		btnPagar.addActionListener(this);
		btnPagar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnPagar);

		btnTabla = new JButton("Tabla");
		btnTabla.setIcon(new ImageIcon(DlgComisiones.class.getResource("/img/btn_tabla.png")));
		btnTabla.addActionListener(this);
		btnTabla.setBounds(300, 72, 146, 25);
		getContentPane().add(btnTabla);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgComisiones.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgComisiones.class.getResource("/img/btn_borrar.png")));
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
		if (e.getSource() == btnCalcular) {
			actionPerformedBtnCalcular(e);
		}
		if (e.getSource() == btnPagar) {
			actionPerformedBtnPagar(e);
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

	protected void actionPerformedBtnCalcular(ActionEvent e) {
		// Tarea 1: Calcular — lo programa el grupo
	}

	protected void actionPerformedBtnPagar(ActionEvent e) {
		// Tarea 2: Pagar — lo programa el grupo
	}

	protected void actionPerformedBtnTabla(ActionEvent e) {
		// Tarea 3: Tabla — lo programa el grupo
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboVendedor.setSelectedIndex(0);
		txtVentasMes.setText("");
		textArea.setText("");
		cboVendedor.requestFocus();
	}
}
