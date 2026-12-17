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
	
	/// VARIABLE BTN 2
	double importeUltimoReembolso = 0;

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
		cboMotivo.setModel(
				new DefaultComboBoxModel<String>(new String[] { "Fallado", "No le gustó", "Talla equivocada" }));
		cboMotivo.setBounds(125, 108, 160, 23);
		getContentPane().add(cboMotivo);

		btnDevolver = new JButton("Devolver");
		btnDevolver.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/btn_devolver.png")));
		btnDevolver.addActionListener(this);
		btnDevolver.setBounds(300, 12, 146, 25);
		getContentPane().add(btnDevolver);

		btnReembolsar = new JButton("Reembolsar");
		btnReembolsar.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/btn_reembolsar.png")));
		btnReembolsar.addActionListener(this);
		btnReembolsar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnReembolsar);

		btnTabla = new JButton("Tabla");
		btnTabla.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/btn_tabla.png")));
		btnTabla.addActionListener(this);
		btnTabla.setBounds(300, 72, 146, 25);
		getContentPane().add(btnTabla);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgDevolucion.class.getResource("/img/btn_borrar.png")));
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
	// Variables Globales
	int colchonesDevueltos = 0;
	int cantidadDeDevoluciones = 0;
	double totalReembolsado = 0;
		
		protected void actionPerformedBtnDevolver(ActionEvent e) {
			// Tarea 1: Devolver — lo programa el grupo
			
			// Declaración de variables

			int modelo, cantidad, dias, porcentaje, respuesta;
			double precio, reembolso;
			String motivo;
			
			// Entrada de datos
			modelo = cboModelo.getSelectedIndex();
			cantidad = Integer.parseInt(txtCantidad.getText());
			dias = Integer.parseInt(txtDias.getText());
			motivo = cboMotivo.getSelectedItem().toString();
			
			// Proceso de cálculo
			if(cantidad <= 0) {
				JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que 0.");
				return;
			}		

			if(dias > 30) {
				JOptionPane.showMessageDialog(this, "Pasaron más de 30 días: no se acepta.");
				return;
			}
			
			if(modelo == 0) {
				precio = DulceDescanso.precioColchon0;
			} else if(modelo == 1) {
				precio = DulceDescanso.precioColchon1;
			} else if(modelo == 2) {
				precio = DulceDescanso.precioColchon2;
			} else if(modelo == 3) {
				precio = DulceDescanso.precioColchon3;
			} else {
				precio = DulceDescanso.precioColchon4;
			}

			if(motivo.equals("Fallado")) {
				porcentaje = 100;
			} else if(dias <= 7) {
				porcentaje = 90;
			} else if(dias <= 15) {
				porcentaje = 70;
			} else {
				porcentaje = 50;
			}
			
			reembolso = precio * cantidad * porcentaje / 100;

			respuesta = JOptionPane.showConfirmDialog(this, "¿Registrar la devolución\npor S/ " + reembolso + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
			if(respuesta != JOptionPane.YES_OPTION) {
				return;
			}

			cantidadDeDevoluciones++;
			colchonesDevueltos += cantidad;
			totalReembolsado += reembolso;
			
			// Salida de resultados
			textArea.setText("DEVOLUCIÓN REGISTRADA \n\n");
			textArea.append("Modelo : " + cboModelo.getSelectedItem() + "\n");
			textArea.append("Cantidad : " + cantidad + "\n");
			textArea.append("Días : " + dias + "\n");
			textArea.append("Motivo : " + motivo + "\n");
			textArea.append("Porcentaje : " + porcentaje + " %\n");
			textArea.append("Reembolso : S/ " + reembolso);

		}

	protected void actionPerformedBtnReembolsar(ActionEvent e) {
		// Tarea 2: Reembolsar — lo programa el grupo

		// Declaración de variables locales

		int opcion = 0;
		double recibe = 0;
		String Temporal, tipo_Pago = "";

		// Se Valida si ya se registró una devolución (IMPORTAR JOPTIONPANE Ctrl + Shift
		// + O)

		if (importeUltimoReembolso == 0) {
			JOptionPane.showMessageDialog(this, "Primero registra una devolución.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Se Pide la forma de devolución validando con do-while

		do {
			Temporal = JOptionPane.showInputDialog(this,
					"¿Cómo devolvemos el dinero?\n1 Efectivo · 2 Tarjeta · 3 Vale (+10 %)", "Reembolsar",
					JOptionPane.QUESTION_MESSAGE);

			if (Temporal == null) {
				return;
			}

			opcion = Integer.parseInt(Temporal);

			if (opcion < 1 || opcion > 3) {
				JOptionPane.showMessageDialog(this, "Elige Opcion 1, Opcion 2 o Opcion 3.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
			}
		} while (opcion < 1 || opcion > 3);

		// Se Calcula el monto a recibir según la opción elegida

		switch (opcion) {
		case 1:
			tipo_Pago = "Efectivo";
			recibe = importeUltimoReembolso;
			break;
		case 2:
			tipo_Pago = "Tarjeta";
			recibe = importeUltimoReembolso;
			break;
		case 3:
			tipo_Pago = "Vale (+10 %)";
			recibe = importeUltimoReembolso * 1.10;
			break;
		}

		// Salida de resultados

		textArea.setText("REEMBOLSO\n");
		textArea.append("Reembolso : S/ " + String.format("%.2f", importeUltimoReembolso) + "\n");
		textArea.append("Forma     : " + tipo_Pago + "\n");
		textArea.append("Recibe    : S/ " + String.format("%.2f", recibe));

	}

	protected void actionPerformedBtnTabla(ActionEvent e) {
		// Tarea 3: Tabla — lo programa el grupo

		try {
			// 1. Leer datos de la ventana
			int modelo = cboModelo.getSelectedIndex();
			int cantidad = Integer.parseInt(txtCantidad.getText().trim());

			// 2. Validar
			if (cantidad <= 0) {
				javax.swing.JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que 0.");
				txtCantidad.requestFocus();
				return;
			}

			// 3. Precio del modelo (variables globales de DulceDescanso)
			double precio;
			switch (modelo) {
			case 0:
				precio = DulceDescanso.precioColchon0;
				break;
			case 1:
				precio = DulceDescanso.precioColchon1;
				break;
			case 2:
				precio = DulceDescanso.precioColchon2;
				break;
			case 3:
				precio = DulceDescanso.precioColchon3;
				break;
			default:
				precio = DulceDescanso.precioColchon4;
				break;
			}

			// 4. Una fila cada 5 días: 5, 10, 15, 20, 25 y 30
			textArea.setText("Días  %    Reembolso\n");
			for (int dias = 5; dias <= 30; dias += 5) {
				int porcentaje;
				if (dias <= 5) {
					porcentaje = 90;
				} else if (dias <= 15) {
					porcentaje = 70;
				} else {
					porcentaje = 50;
				}
				double reembolso = precio * cantidad * porcentaje / 100.0;
				textArea.append(
						String.format(java.util.Locale.US, "%3d  %3d   S/ %.2f\n", dias, porcentaje, reembolso));
			}
		} catch (NumberFormatException ex) {
			javax.swing.JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida.");
			txtCantidad.requestFocus();
		}
	}

	
	protected void actionPerformedBtnResumen(ActionEvent e) {

	    // TAREA 4: BOTON RESUMEN

	    // 1. Verificar si existen devoluciones
	    if (cantidadDeDevoluciones == 0) {

	        textArea.setText("Aún no hay devoluciones.");

	        return;
	    }

	    // 2. Calcular el promedio
	    double promedio = totalReembolsado / cantidadDeDevoluciones;

	    // 3. Mostrar el encabezado
	    textArea.setText("RESUMEN DE DEVOLUCIONES\n");

	    // 4. Mostrar la cantidad de devoluciones
	    textArea.append("Devoluciones : "
	            + cantidadDeDevoluciones + "\n");

	    // 5. Mostrar el total reembolsado
	    textArea.append(String.format(
	            "Reembolsado : S/ %.2f\n",
	            totalReembolsado));

	    // 6. Mostrar el promedio
	    textArea.append(String.format(
	            "Promedio    : S/ %.2f\n",
	            promedio));

	    // 7. Mostrar los cinco modelos al 90 %
	    textArea.append("Máximo (90 %):\n");

	    textArea.append(String.format(
	            " %-12s S/ %.2f\n",
	            "Suavestar",
	            DulceDescanso.precioColchon0 * 0.90));

	    textArea.append(String.format(
	            " %-12s S/ %.2f\n",
	            "Springwall",
	            DulceDescanso.precioColchon1 * 0.90));

	    textArea.append(String.format(
	            " %-12s S/ %.2f\n",
	            "Paraiso",
	            DulceDescanso.precioColchon2 * 0.90));

	    textArea.append(String.format(
	            " %-12s S/ %.2f\n",
	            "Drimer",
	            DulceDescanso.precioColchon3 * 0.90));

	    textArea.append(String.format(
	            " %-12s S/ %.2f\n",
	            "Cisne",
	            DulceDescanso.precioColchon4 * 0.90));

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
