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
		btnApartar.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/btn_apartar.png")));
		btnApartar.addActionListener(this);
		btnApartar.setBounds(300, 12, 146, 25);
		getContentPane().add(btnApartar);

		btnAbonar = new JButton("Abonar");
		btnAbonar.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/btn_abonar.png")));
		btnAbonar.addActionListener(this);
		btnAbonar.setBounds(300, 42, 146, 25);
		getContentPane().add(btnAbonar);

		btnPlan = new JButton("Plan");
		btnPlan.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/btn_plan.png")));
		btnPlan.addActionListener(this);
		btnPlan.setBounds(300, 72, 146, 25);
		getContentPane().add(btnPlan);

		btnResumen = new JButton("Resumen");
		btnResumen.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/btn_resumen.png")));
		btnResumen.addActionListener(this);
		btnResumen.setBounds(300, 102, 146, 25);
		getContentPane().add(btnResumen);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setIcon(new ImageIcon(DlgApartado.class.getResource("/img/btn_borrar.png")));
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

	// Variables globales
		int cantidadApartados;
		double saldoUltimoApartado, abonoUltimoApartado;

	protected void actionPerformedBtnApartar(ActionEvent e) {
			
		// Declaracion de variable
		int modelo;
		double precio,adelanto,adelantoMinimo ,saldo, abonoSemanal;
			
		// Ingreso de datos
		modelo = cboModelo.getSelectedIndex();
		abonoSemanal = Double.parseDouble(txtAbonoSemanal.getText());
		adelanto = Double.parseDouble(txtAdelanto.getText());
		// Precio segun modelo
		if (modelo == 0) {
			precio  = DulceDescanso.precioColchon0;
		}else if (modelo == 1) {
			precio = DulceDescanso.precioColchon1;
		}else if (modelo == 2) {
			precio = DulceDescanso.precioColchon2;
		}else if (modelo == 3) {
			precio = DulceDescanso.precioColchon3;
		} else {
			precio = DulceDescanso.precioColchon4;
		}
		// Adelanto minimo 20%
		adelantoMinimo = precio *0.20;
		if(adelanto < adelantoMinimo ) {
			JOptionPane.showMessageDialog(
					this,
					"EL ADELANTO MINIMO ES S/" + String.format("%.2f" ,adelantoMinimo) + "\n",
					"DULCE DESCANSO",
					JOptionPane.ERROR_MESSAGE);
			return ;
		}
		// Abono semanal mayor a 0
		if ( abonoSemanal <= 0 ) {
			JOptionPane.showMessageDialog(
					this,
					"EL ABONO DEBE SER MAYOR QUE 0",
					"DULCE DESCANSO",
					JOptionPane.ERROR_MESSAGE);
			return;
		}
		// Ventana de confirmacion 
		int opcion = JOptionPane.showConfirmDialog(
				this,
				"Apartar un "+ cboModelo.getSelectedItem()+ " con S/ " + adelanto + "?",
				"CONFIRMAR",
				JOptionPane.YES_NO_OPTION);
		if (opcion != JOptionPane.YES_OPTION) {
			return;
		}
			
		//Calculo de saldo 
		saldo = precio - adelanto;
			
		// Cálculo y actualización acumulada de las 3 variables globales
		cantidadApartados++;
		saldoUltimoApartado += saldo;
		abonoUltimoApartado += abonoSemanal;
			
		//Mostrar resultados
		textArea.setText("APARTADO N°:" + cantidadApartados + "\n");
		textArea.append("Modelo           : " + cboModelo.getSelectedItem() + "\n");
		textArea.append("Importe precio   : " + precio + "\n");
		textArea.append("Importe adelanto : " + adelanto + "\n");
		textArea.append("Importe saldo    : " + saldo + "\n");
		textArea.append("Abono            : " + abonoSemanal + " por semana");

	}

	protected void actionPerformedBtnAbonar(ActionEvent e) {
		//Declaracion de variables
		double abono;
		
		// Proceso de calculo
		if (saldoUltimoApartado <= 0) {
		    JOptionPane.showMessageDialog(this, "No hay saldo pendiente.");
		    return;
		}
				
		abono = pedirAbono();
		
		if (abono == -1) {
			return;
		}
		
		double saldoAntes = saldoUltimoApartado;
		saldoUltimoApartado -= abono;
		
		if (saldoUltimoApartado == 0) {
		    JOptionPane.showMessageDialog(this, "¡Colchón pagado! Ya puede llevarlo.");
		}
		
		// Salida de resultados
		textArea.setText("ABONO \n");
		textArea.append("Saldo antes : " + saldoAntes + "\n");
		textArea.append("Abona       : " + abono + "\n");
		textArea.append("Saldo ahora : " + saldoUltimoApartado + "\n");
	}

	private double pedirAbono() {
		while (true) {
			String entrada = JOptionPane.showInputDialog(this, "¿Cuánto abona? \n Saldo: S/ " + saldoUltimoApartado);
			if (entrada == null) {
				return -1;
			}
			double abono = Double.parseDouble(entrada);
			if (abono >= 0.01 && abono <= saldoUltimoApartado) {
				return abono;
			}
			JOptionPane.showMessageDialog(this, "El abono debe ser de S/ 0.01 a S/ " + saldoUltimoApartado);
		}
	}

	protected void actionPerformedBtnPlan(ActionEvent e) {
		
		if (saldoUltimoApartado <= 0) {
			JOptionPane.showMessageDialog(this, "No hay saldo pendiente.");
			return;
		}
		double saldo = saldoUltimoApartado; // Copia para no tocar la global
		int semana = 0;
		textArea.setText("Semana\tAbono\tSaldo\n");
		
		while (saldo > 0) {
			semana++;
			double abono = Math.min(saldo, abonoUltimoApartado); // Elige el menor: el abono normal o lo que falta
			saldo -= abono;

			textArea.append(semana + "\tS/ " + abono + "\tS/ " + saldo + "\n");
		}
		textArea.append("Termina en " + semana + " semanas.");
	}

	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
		if (cantidadApartados == 0) {
			JOptionPane.showMessageDialog(this, "Aún no hay apartados.");
			return;
		}
		// Calcular semanas restantes redondeadas hacia arriba
		int semanas = (int) Math.ceil(saldoUltimoApartado / abonoUltimoApartado);

		// Mostrar resumen general
		textArea.setText("RESUMEN DE APARTADOS\n");
		textArea.append("Apartados\t: " + cantidadApartados + "\n");
		textArea.append("Saldo último\t: S/ " + saldoUltimoApartado + "\n");
		textArea.append("Faltan\t: " + semanas + " semanas\n");
		textArea.append("Adelanto mínimo:\n");

		// Listar los 5 modelos reutilizando tu combo y tus métodos
		for (int i = 0; i < 5; i++) {
			String modelo = cboModelo.getItemAt(i).toString();
			double precioModelo = 0 ;
			if ( i == 0) {
				precioModelo  = DulceDescanso.precioColchon0;
			}else if (i == 1) {
				precioModelo = DulceDescanso.precioColchon1;
			}else if (i == 2) {
				precioModelo = DulceDescanso.precioColchon2;
			}else if (i == 3) {
				precioModelo = DulceDescanso.precioColchon3;
			} else {
				precioModelo = DulceDescanso.precioColchon4;
			}
			double minimo = precioModelo * 0.20;
			textArea.append(
					"  " + String.format("%-12s", modelo) +
					" S/ " + String.format("%.2f",minimo) + "\n");
		}
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtAdelanto.setText("");
		txtAbonoSemanal.setText("");
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
