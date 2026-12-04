package dulcedescanso;

import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

// Ayuda › Acerca de Dulce Descanso
public class DlgAcercaDe extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblCurso;
	private JLabel lblInstituto;
	private JLabel lblGrupos;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgAcercaDe dialog = new DlgAcercaDe();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgAcercaDe() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgAcercaDe.class.getResource("/img/acercade.png")));
		setTitle("Acerca de Dulce Descanso");
		setBounds(100, 100, 400, 260);
		getContentPane().setLayout(null);

		lblTitulo = new JLabel("Dulce Descanso 1.0");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitulo.setBounds(10, 15, 364, 30);
		getContentPane().add(lblTitulo);

		lblCurso = new JLabel("Introducción a la Algoritmia");
		lblCurso.setHorizontalAlignment(SwingConstants.CENTER);
		lblCurso.setBounds(10, 60, 364, 20);
		getContentPane().add(lblCurso);

		lblInstituto = new JLabel("Cibertec · 2026");
		lblInstituto.setHorizontalAlignment(SwingConstants.CENTER);
		lblInstituto.setBounds(10, 85, 364, 20);
		getContentPane().add(lblInstituto);

		lblGrupos = new JLabel("Proyecto del curso · Grupos 1 al 10");
		lblGrupos.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrupos.setBounds(10, 110, 364, 20);
		getContentPane().add(lblGrupos);

		btnCerrar = new JButton("Cerrar");
		btnCerrar.setIcon(new ImageIcon(DlgAcercaDe.class.getResource("/img/btn_cerrar.png")));
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(132, 160, 120, 25);
		getContentPane().add(btnCerrar);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}

	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
}
