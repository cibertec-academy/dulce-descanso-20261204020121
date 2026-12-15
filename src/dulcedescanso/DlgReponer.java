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
		txtCantidad.setText("0");  // Valor por defecto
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
	
	//DECLARACION VARIABLES GLOGABLES "PEDIR"
	
	double importeTotalPedidos;
	int	unidadesPorRecibir,modeloUltimoPedido;
	String modeloNombreUltimoPedido;
	

	protected void actionPerformedBtnRevisar(ActionEvent e) {
		// Tarea 1: Revisar — Irwin García
		
		//DECLARACION DE VARIABLES
		int stock,contador=0;
		String accion;
		boolean pedido;
				
		//ENTRADA DE DATOS
		// No se tiene entrada de datos
		
		//PROCESO DE DATOS
		for (int modelo = 0; modelo <= 4; modelo++) {
			stock = obtenerStock(modelo);
			pedido = obtenerAccion(stock);
			
			//Obtener cuantos modelos necesitan reposicion
			if (pedido==true) {
				contador++;
				accion="Pedir";
			} else {
				accion="";
			}
			
		//SALIDA DE RESULTADOS
			imprimir(modelo,stock,accion,contador);
		}
	}
	
	//Método para Imprimir
	void imprimir(int modelo, int stock, String accion, int contador) {
		
		if (modelo==0) {
			textArea.setText("MODELO     STOCK  ACCION\n\n");
			textArea.append("Suavestar    "+stock+"    "+accion+ "\n");
		}
		if (modelo==1) {
			textArea.append("Springwall   "+stock+"    "+accion+ "\n");
		}
		if (modelo==2) {
			textArea.append("Paraiso      "+stock+"    "+accion+ "\n");
		}
		if (modelo==3) {
			textArea.append("Drimer       "+stock+"    "+accion+ "\n");
		}		
		if (modelo==4) {
			textArea.append("Cisne        "+stock+"    "+accion+ "\n");
			textArea.append("MODELOS POR PEDIR:  "+contador);
		}
	}
	
	//Método para saber si se pide o no
	boolean obtenerAccion(int stock) {
		
		boolean pedido;
		
		if (stock < 5) {
			pedido = true;
			}
		else {
			pedido = false;
		}
		return pedido;
	}

	//Método para obtener stock 
	
	int obtenerStock(int modelo) {
		
		int stock=0;
		
		if(modelo==0) { 
			stock = DulceDescanso.stockColchon0;
			
		} else if (modelo==1) {
			stock = DulceDescanso.stockColchon1;
			
		} else if (modelo==2) {
			stock = DulceDescanso.stockColchon2;
			
		} else if (modelo==3) {
			stock = DulceDescanso.stockColchon3;

		} else if (modelo==4) {
			stock = DulceDescanso.stockColchon4;

		}
		return stock;
	}
	
	
	protected void actionPerformedBtnPedir(ActionEvent e) {
		
		// Tarea 2: Pedir — lo programa el grupo
		
		//DECLARACIÓN DE VARIABLES
		int modelo,cantidad=0;
		double precio,costo,costoSubTotal,descuento,costoTotal;
		String modeloNombre;
		
		//ENTRADA DE DATOS
		modelo = cboModelo.getSelectedIndex();
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		if(cantidad <= 0) {
			JOptionPane.showMessageDialog(
				this, 
				"Ingresa una Cantidad válida",
				"Validación Dulce Descanso",
				JOptionPane.ERROR_MESSAGE);
			
			txtCantidad.requestFocus();
			return;
		}
		
		//PROCESO DE DATOS
		
		modeloNombre = obtenerModeloNombre(modelo);
		precio = obtenerPrecio(modelo);
		costo = obtenerCosto(precio);
		costoSubTotal = obtenerSubTotalCosto(costo,cantidad);
		descuento = obtenerDescuento(costoSubTotal,cantidad);
		costoTotal = obtenerTotalCosto(costoSubTotal,descuento);
		
		int r = JOptionPane.showConfirmDialog(
				this,
				"Pedir la cantidad de: "+cantidad + " colchones "+modeloNombre+"\n"+
				"Por el Monto de: S/. "+costoTotal+"?",
				"Confirmar",
				JOptionPane.YES_NO_OPTION
				);
		
		//SALIDA DE RESULTADOS
		if (r==0) {
			imprimir(modeloNombre,cantidad,costo,costoSubTotal,descuento,costoTotal);
			
			importeTotalPedidos = costoTotal;
			unidadesPorRecibir = cantidad;
			modeloUltimoPedido = modelo;
			modeloNombreUltimoPedido = modeloNombre;
		}
	}
	
	void imprimir(String modeloNombre, double cantidad,
			double costo, double costoSubTotal, 
			double descuento, double costoTotal) {
	
		textArea.setText("PEDIDO AL PROVEEDOR N° 1\n\n");
		textArea.append("Modelo 		: " + modeloNombre + "\n");
		textArea.append("Cantidad 	: " + cantidad + "\n");
		textArea.append("Costo c/u 	: " + costo + "\n");
		textArea.append("Sub Total 	: " + costoSubTotal + "\n");
		textArea.append("Descuento 	: " + descuento + "\n");
		textArea.append("Total 		: " + costoTotal);
	}
	
	double obtenerTotalCosto(double costoSubTotal, double descuento) {
		double total;
		
		total = costoSubTotal - descuento;
		
		return total;
	}

	double obtenerDescuento(double costoSubTotal, int cantidad) {
		double descuento;
		
		if (cantidad >= 20) {
			descuento = costoSubTotal * 0.08;
		} else {
			descuento = 0;
		}
		
		return descuento;
	}
	
	double obtenerSubTotalCosto(double costo, int cantidad) {
		double costoSubTotal;
		
		costoSubTotal = costo * cantidad;
		
		return costoSubTotal;
	}
	
	
	double obtenerCosto(double precio) {
		double costo;
		
		costo = precio * 0.60;
				
		return costo;
	}
	
	
	double obtenerPrecio (int modelo ) {
		
		double precio;
		
		if (modelo==0) {
			precio = DulceDescanso.precioColchon0;
		} else if (modelo==1) {
			precio = DulceDescanso.precioColchon1;
		} else if (modelo==2) {
			precio = DulceDescanso.precioColchon2;
		} else if (modelo==3) {
			precio = DulceDescanso.precioColchon3;
		} else {
			precio = DulceDescanso.precioColchon4;
		}
		return precio;
	}
	
	
	String obtenerModeloNombre (int modelo ) {
		
		String modeloNombre;
		
		if (modelo==0) {
			modeloNombre = "Suavestar";
		} else if (modelo==1) {
			modeloNombre = "Springwall";
		} else if (modelo==2) {
			modeloNombre = "Paraiso";
		} else if (modelo==3) {
			modeloNombre = "Drimer";
		} else {
			modeloNombre = "Cisne";
		}
		return modeloNombre;
	}

	protected void actionPerformedBtnRecibir(ActionEvent e) {
		// Tarea 3: Recibir — lo programa el grupo
		
		//DECLARACIÓN DE VARIABLES
		int cantidadRecibida,stock,antiguoStock,nuevoStock;
	
		
		//ENTRADA DE DATOS		
		
		if(unidadesPorRecibir <= 0) {
			JOptionPane.showMessageDialog(
				this, 
				"No hay pedidos por recibir",
				"Validación Dulce Descanso",
				JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		cantidadRecibida = obtenerCantidadRecibida();
		
		
		if (cantidadRecibida <= 0 || cantidadRecibida> unidadesPorRecibir) {
		    JOptionPane.showMessageDialog(
		    		this, "Deben de llegar un número de unidades \n"+
		    		"de 1 a "+unidadesPorRecibir);
		    		    
		    cantidadRecibida = obtenerCantidadRecibida();
		}
		
		//PROCESO DE DATOS
		
		stock = obtenerStockReponer(modeloUltimoPedido);
		nuevoStock = stock + cantidadRecibida;
		antiguoStock = obtenerStockAntiguo(modeloUltimoPedido);
		actualizarNuevoStock(modeloUltimoPedido,nuevoStock);
		unidadesPorRecibir = unidadesPorRecibir - cantidadRecibida;
		
		//SALIDA DE RESULTADOS
		
		imprimir (modeloNombreUltimoPedido,cantidadRecibida,antiguoStock,nuevoStock,unidadesPorRecibir);
	}
	
	void imprimir (String modeloNombreUltimoPedido,int cantidadRecibida,
			int antiguoStock,int nuevoStock, int unidadesPorRecibir) {
		textArea.setText("RECEPCIÓN: \n\n");
		textArea.append("Modelo : " + modeloNombreUltimoPedido + "\n");
		textArea.append("Llegaron : " + cantidadRecibida + "\n");
		textArea.append("Stock antes : " + antiguoStock + "\n");
		textArea.append("Stock ahora : " + nuevoStock+ "\n");
		textArea.append("Unidades por Recibir : " + unidadesPorRecibir);
	}
	
	void actualizarNuevoStock(int modeloUltimoPedido,int nuevostock) {
		
		if (modeloUltimoPedido==0) {
			DulceDescanso.stockColchon0  = nuevostock;
		} else if (modeloUltimoPedido==1) {
			DulceDescanso.stockColchon1 = nuevostock;
		} else if (modeloUltimoPedido==2) {
			DulceDescanso.stockColchon2 = nuevostock;
		} else if (modeloUltimoPedido==3) {
			DulceDescanso.stockColchon3 = nuevostock;
		} else if (modeloUltimoPedido==4) {
			DulceDescanso.stockColchon4 = nuevostock;
		}
		
	}
	
	int obtenerStockAntiguo(int modeloUltimoPedido) {
		
		int antiguoStock=0;
		
		if (modeloUltimoPedido==0) {
			antiguoStock = DulceDescanso.stockColchon0;
		} else if (modeloUltimoPedido==1) {
			antiguoStock = DulceDescanso.stockColchon1;
		} else if (modeloUltimoPedido==2) {
			antiguoStock = DulceDescanso.stockColchon2;
		} else if (modeloUltimoPedido==3) {
			antiguoStock = DulceDescanso.stockColchon3;
		} else if (modeloUltimoPedido==4) {
			antiguoStock = DulceDescanso.stockColchon4 ;
		}
		return antiguoStock;
	}
	
	int obtenerStockReponer(int modeloUltimoPedido) {
		
		int stock=0;
		
		if (modeloUltimoPedido==0) {
			stock = DulceDescanso.stockColchon0;
		} else if (modeloUltimoPedido==1) {
			stock = DulceDescanso.stockColchon1;
		} else if (modeloUltimoPedido==2) {
			stock = DulceDescanso.stockColchon2;
		} else if (modeloUltimoPedido==3) {
			stock = DulceDescanso.stockColchon3;
		} else if (modeloUltimoPedido==4) {
			stock = DulceDescanso.stockColchon4;
		}
		
		return stock;
	}

	int obtenerCantidadRecibida () {
		
		int cantidadRecibida;
		
		cantidadRecibida = Integer.parseInt(
			    JOptionPane.showInputDialog(
			    		this, "¿Cuantos colchones llegaron?\n"+
			    		"Esperamos "+unidadesPorRecibir+" colchones "+"\n"+
			    		"del modelo: "+modeloNombreUltimoPedido)
			);
		
			
			return cantidadRecibida;
	}
	
	protected void actionPerformedBtnResumen(ActionEvent e) {
		// Tarea 4: Resumen — lo programa el grupo
		
		//DECLARACION DE VARIABLES
		String nombreModelo;
		double precio,costo;
		
		//ENTRADA DE DATOS
		// No existe ingreso de datos
		
		//PROCESO DE DATOS
		
		if (importeTotalPedidos <= 0) {
		    JOptionPane.showMessageDialog(
		    		this, "Aún no hay pedidos");
		}
		

		//SALIDA DE RESULTADOS
		
		imprimirCabecera(importeTotalPedidos,unidadesPorRecibir);
		
		for(int modelo=0; modelo<=4; modelo++) {
			
			nombreModelo = obtenerModeloNombre(modelo);
			precio = obtenerPrecio(modelo);
			costo = obtenerCosto(precio);
	
			imprimirDetalle(nombreModelo,costo);
	   
		}
		
	}
	void imprimirCabecera(double importeTotalPedidos, int unidadesPorRecibir) {
			
		textArea.setText("RESUMEN DE PEDIDOS\n\n");
		textArea.append("Gastado		: " + importeTotalPedidos + "\n");
		textArea.append("Por Recibir 	: " + unidadesPorRecibir + "\n");
		textArea.append("COSTO AL PROVEEDOR	: \n\n");
	}
	
	void imprimirDetalle(String nombreModelo,double costo) {
		textArea.append(nombreModelo+"		S/. " + costo + "\n");
	}

	
	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		textArea.setText("");
		cboModelo.requestFocus();
	}
}
