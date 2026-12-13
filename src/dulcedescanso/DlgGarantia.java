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

// Grupo 7 · Garantía  (menú Servicios › Garantía)
// La ventana ya está armada: NO se toca la GUI. Solo se programa dentro de los botones.
public class DlgGarantia extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblModelo;
	private JComboBox<String> cboModelo;
	private JLabel lblAnosUso;
	private JTextField txtAnosUso;
	private JLabel lblFalla;
	private JComboBox<String> cboFalla;
	private JButton btnEvaluar;
	private JButton btnCobrar;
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
			DlgGarantia dialog = new DlgGarantia();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgGarantia() {
		setModal(true);
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(DlgGarantia.class.getResource("/img/garantia.png")));
		setTitle("Garantía");
		setBounds(100, 100, 466, 480);
		getContentPane().setLayout(null);

		lblModelo = new JLabel("Modelo");
		lblModelo.setBounds(10, 12, 110, 23);
		getContentPane().add(lblModelo);

		cboModelo = new JComboBox<String>();
		cboModelo.setModel(new DefaultComboBoxModel<String>(new String[] {"Suavestar", "Springwall", "Paraiso", "Drimer", "Cisne"}));
		cboModelo.setBounds(125, 12, 160, 23);
		getContentPane().add(cboModelo);

		lblAnosUso = new JLabel("Años de uso");
		lblAnosUso.setBounds(10, 44, 110, 23);
		getContentPane().add(lblAnosUso);

		txtAnosUso = new JTextField();
		txtAnosUso.setBounds(125, 44, 160, 23);
		getContentPane().add(txtAnosUso);
		txtAnosUso.setColumns(10);

		lblFalla = new JLabel("Falla");
		lblFalla.setBounds(10, 76, 110, 23);
		getContentPane().add(lblFalla);

		cboFalla = new JComboBox<String>();
		cboFalla.setModel(new DefaultComboBoxModel<String>(new String[] {"Resorte roto", "Tela rota", "Hundimiento"}));
		cboFalla.setBounds(125, 76, 160, 23);
		getContentPane().add(cboFalla);

		btnEvaluar = new JButton("Evaluar");
		btnEvaluar.setIcon(new ImageIcon(DlgGarantia.class.getResource("/img/btn_evaluar.png")));
		btnEvaluar.addActionListener(this);
		btnEvaluar.setBounds(300, 12, 146, 25);
		getContentPane().add(btnEvaluar);

		btnCobrar = new JButton("Cobrar");
		btnCobrar.setIcon(new ImageIcon(DlgGarantia.class.getResource("/img/btn_cobrar.png")));
		btnCobrar.addActionListener(this);
		btnCobrar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnCobrar);

		btnTabla = new JButton("Tabla");
		btnTabla.setIcon(new ImageIcon(DlgGarantia.class.getResource("/img/btn_tabla.png")));
		btnTabla.addActionListener(this);
		btnTabla.setBounds(300, 72, 146, 25);
		getContentPane().add(btnTabla);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgGarantia.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgGarantia.class.getResource("/img/btn_borrar.png")));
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

	// Variables globales del grupo 7 (Garantía): empiezan en 0
	int cantidadReparaciones = 0;
	double importeTotalReparaciones = 0;
	double importeUltimaReparacion = 0;

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnEvaluar) {
			actionPerformedBtnEvaluar(e);
		}
		if (e.getSource() == btnCobrar) {
			actionPerformedBtnCobrar(e);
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

	protected void actionPerformedBtnEvaluar(ActionEvent e) {
		int modelo, anios, falla, garantia, fuera, r;
		double costoBase, costo;

		modelo = cboModelo.getSelectedIndex();
		falla = cboFalla.getSelectedIndex();
		try {
			anios = Integer.parseInt(txtAnosUso.getText().trim());
		} catch (NumberFormatException e1) {
			JOptionPane.showMessageDialog(this, "Escribe los años como número entero.",
					"Dulce Descanso", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (anios < 0) {
			JOptionPane.showMessageDialog(this, "Los años deben ser 0 o más.",
					"Dulce Descanso", JOptionPane.ERROR_MESSAGE);
			return;
		}

		garantia = obtenerGarantia(modelo);
		costoBase = obtenerCostoBase(falla);
		fuera = obtenerAniosFuera(anios, garantia);
		costo = calcularCosto(fuera, costoBase);

		r = JOptionPane.showConfirmDialog(this,
				"¿Registrar la reparación por S/ " + soles(costo) + "?",
				"Confirmar", JOptionPane.YES_NO_OPTION);
		if (r == JOptionPane.YES_OPTION) {
			cantidadReparaciones++;
			importeTotalReparaciones += costo;
			importeUltimaReparacion = costo;
			mostrarReparacion(garantia, anios, fuera, costo);
		}
	}

	void mostrarReparacion(int garantia, int anios, int fuera, double costo) {
		textArea.setText("REPARACIÓN N° " + cantidadReparaciones + "\n");
		textArea.append("Modelo   : " + cboModelo.getSelectedItem() + "\n");
		textArea.append("Garantía : " + garantia + " años\n");
		textArea.append("Uso      : " + anios + " años\n");
		textArea.append("Fuera    : " + fuera + " años\n");
		textArea.append("Falla    : " + cboFalla.getSelectedItem() + "\n");
		textArea.append("Costo    : S/ " + soles(costo));
	} 
	

	protected void actionPerformedBtnCobrar(ActionEvent e) {
		// Tarea 2: Cobrar — lo programa el grupo
	}

	protected void actionPerformedBtnTabla(ActionEvent e) {
		// Tarea 3: Tabla — lo programa el grupo
		int modelo = cboModelo.getSelectedIndex();
		int falla = cboFalla.getSelectedIndex();
		mostrarTabla(modelo, falla);		
	}

	// =========================================================
		// Tarea 4 · Resumen
		// =========================================================
		protected void actionPerformedBtnResumen(ActionEvent e) {
			if (cantidadReparaciones == 0) {
				JOptionPane.showMessageDialog(this, "Primero evalúa una reparación.",
						"Dulce Descanso", JOptionPane.WARNING_MESSAGE);
				return;
			}
			mostrarResumen();
		}

		void mostrarResumen() {
			textArea.setText("RESUMEN DE REPARACIONES\n");
			textArea.append("Cantidad de reparaciones : " + cantidadReparaciones + "\n");
			textArea.append("Importe total            : S/ " + soles(importeTotalReparaciones) + "\n");
			textArea.append("Última reparación        : S/ " + soles(importeUltimaReparacion));
		}

	// =========================================================
	// INTEGRANTE 1 (LÍDER): Métodos base compartidos
	// =========================================================
	int obtenerGarantia(int modelo) {
		int garantia;
		if (modelo == 0) {
			garantia = DulceDescanso.garantiaColchon0;
		} else if (modelo == 1) {
			garantia = DulceDescanso.garantiaColchon1;
		} else if (modelo == 2) {
			garantia = DulceDescanso.garantiaColchon2;
		} else if (modelo == 3) {
			garantia = DulceDescanso.garantiaColchon3;
		} else {
			garantia = DulceDescanso.garantiaColchon4;
		}
		return garantia;
	}

	double obtenerCostoBase(int falla) {
		double costoBase = 0;
		switch (falla) {
			case 0:
				costoBase = 150.0; // Resorte roto
				break;
			case 1:
				costoBase = 80.0;  // Tela rota
				break;
			case 2:
				costoBase = 200.0; // Hundimiento
				break;
		}
		return costoBase;
	}

	int obtenerAniosFuera(int anios, int garantia) {
		int fuera;
		if (anios <= garantia) {
			fuera = 0;
		} else {
			fuera = anios - garantia;
		}
		return fuera;
	}

	double calcularCosto(int fuera, double costoBase) {
		double costo = 0;
		if (fuera > 0) {
			costo = costoBase;
			int i = 1;
			while (i <= fuera) {
				costo *= 1.1;
				i++;
			}
			costo = Math.round(costo * 100) / 100.0;
		}
		return costo;
	}

	String soles(double monto) {
		return String.format(java.util.Locale.ROOT, "%.2f", monto);
	}

	// =========================================================
	// INTEGRANTE 2: Métodos auxiliares de Evaluar
	// =========================================================

	// =========================================================
	// INTEGRANTE 3: Métodos auxiliares de Cobrar
	// =========================================================

	// =========================================================
	// INTEGRANTE 4: Métodos auxiliares de Tabla
	// =========================================================
	void mostrarTabla(int modelo, int falla) {
		int garantia = obtenerGarantia(modelo);
		double costoBase = obtenerCostoBase(falla);
		textArea.setText("");
		textArea.append("Modelo   : " + cboModelo.getSelectedItem() + "\n");
		textArea.append("Falla    : " + cboFalla.getSelectedItem() + "\n");
		textArea.append("Garantía : " + garantia + " años\n\n");
		textArea.append("Años\tEstado\t\tCosto S/\n");
		textArea.append("----\t------\t\t--------\n");
		for (int anios = 1; anios <= garantia + 5; anios++) {
			int fuera = obtenerAniosFuera(anios, garantia);
			double costo = calcularCosto(fuera, costoBase);
			textArea.append(anios + "\t" + obtenerEstado(fuera) + "\t" + soles(costo) + "\n");
		}
	}

	String obtenerEstado(int fuera) {
		String estado;
		if (fuera == 0) {
			estado = "En garantía";
		} else {
			estado = "Fuera     ";
		}
		return estado;
	}
	// =========================================================
	// INTEGRANTE 5: Métodos auxiliares de Resumen
	// =========================================================
}