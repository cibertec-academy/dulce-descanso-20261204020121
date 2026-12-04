package dulcedescanso;

import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

// Dulce Descanso 1.0 · Tienda de colchones
// Proyecto del curso Introducción a la Algoritmia · Cibertec 2026
// Clase principal: tiene el menú y los datos de la tienda que comparten todos los grupos.
public class DulceDescanso extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	// Datos de la tienda (globales compartidas por todos los grupos)
	// Colchón 0
	public static String marcaColchon0 = "Suavestar";
	public static double precioColchon0 = 499.0;
	public static int garantiaColchon0 = 7;
	public static int stockColchon0 = 8;
	// Colchón 1
	public static String marcaColchon1 = "Springwall";
	public static double precioColchon1 = 679.0;
	public static int garantiaColchon1 = 10;
	public static int stockColchon1 = 12;
	// Colchón 2
	public static String marcaColchon2 = "Paraiso";
	public static double precioColchon2 = 479.0;
	public static int garantiaColchon2 = 5;
	public static int stockColchon2 = 2;
	// Colchón 3
	public static String marcaColchon3 = "Drimer";
	public static double precioColchon3 = 749.0;
	public static int garantiaColchon3 = 4;
	public static int stockColchon3 = 4;
	// Colchón 4
	public static String marcaColchon4 = "Cisne";
	public static double precioColchon4 = 389.0;
	public static int garantiaColchon4 = 2;
	public static int stockColchon4 = 15;

	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnArchivo;
	private JMenuItem mntmSalir;
	private JMenu mnMantenimiento;
	private JMenuItem mntmModificarReajustar;
	private JMenuItem mntmReponerStock;
	private JMenu mnVentas;
	private JMenuItem mntmVender;
	private JMenuItem mntmVentaCredito;
	private JMenuItem mntmCotizar;
	private JMenuItem mntmApartado;
	private JMenu mnServicios;
	private JMenuItem mntmDelivery;
	private JMenuItem mntmDevoluciones;
	private JMenuItem mntmGarantia;
	private JMenu mnPersonal;
	private JMenuItem mntmComisiones;
	private JMenu mnAyuda;
	private JMenuItem mntmAcercaDe;
	private JLabel lblFondo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DulceDescanso frame = new DulceDescanso();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public DulceDescanso() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(DulceDescanso.class.getResource("/img/logo64.png")));
		setTitle("Dulce Descanso 1.0");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1116, 704);

		menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		mnArchivo = new JMenu("Archivo");
		mnArchivo.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/archivo.png")));
		menuBar.add(mnArchivo);

		mntmSalir = new JMenuItem("Salir");
		mntmSalir.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/salir.png")));
		mntmSalir.addActionListener(this);
		mnArchivo.add(mntmSalir);

		mnMantenimiento = new JMenu("Mantenimiento");
		mnMantenimiento.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/mantenimiento.png")));
		menuBar.add(mnMantenimiento);

		mntmModificarReajustar = new JMenuItem("Modificar y reajustar");
		mntmModificarReajustar.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/modificar.png")));
		mntmModificarReajustar.addActionListener(this);
		mnMantenimiento.add(mntmModificarReajustar);

		mntmReponerStock = new JMenuItem("Reponer stock");
		mntmReponerStock.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/reponer.png")));
		mntmReponerStock.addActionListener(this);
		mnMantenimiento.add(mntmReponerStock);

		mnVentas = new JMenu("Ventas");
		mnVentas.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/ventas.png")));
		menuBar.add(mnVentas);

		mntmVender = new JMenuItem("Vender");
		mntmVender.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/vender.png")));
		mntmVender.addActionListener(this);
		mnVentas.add(mntmVender);

		mntmVentaCredito = new JMenuItem("Venta a crédito");
		mntmVentaCredito.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/credito.png")));
		mntmVentaCredito.addActionListener(this);
		mnVentas.add(mntmVentaCredito);

		mntmCotizar = new JMenuItem("Cotizar");
		mntmCotizar.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/cotizar.png")));
		mntmCotizar.addActionListener(this);
		mnVentas.add(mntmCotizar);

		mntmApartado = new JMenuItem("Apartado");
		mntmApartado.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/apartado.png")));
		mntmApartado.addActionListener(this);
		mnVentas.add(mntmApartado);

		mnServicios = new JMenu("Servicios");
		mnServicios.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/servicios.png")));
		menuBar.add(mnServicios);

		mntmDelivery = new JMenuItem("Delivery");
		mntmDelivery.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/delivery.png")));
		mntmDelivery.addActionListener(this);
		mnServicios.add(mntmDelivery);

		mntmDevoluciones = new JMenuItem("Devoluciones");
		mntmDevoluciones.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/devolucion.png")));
		mntmDevoluciones.addActionListener(this);
		mnServicios.add(mntmDevoluciones);

		mntmGarantia = new JMenuItem("Garantía");
		mntmGarantia.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/garantia.png")));
		mntmGarantia.addActionListener(this);
		mnServicios.add(mntmGarantia);

		mnPersonal = new JMenu("Personal");
		mnPersonal.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/personal.png")));
		menuBar.add(mnPersonal);

		mntmComisiones = new JMenuItem("Comisiones");
		mntmComisiones.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/comisiones.png")));
		mntmComisiones.addActionListener(this);
		mnPersonal.add(mntmComisiones);

		mnAyuda = new JMenu("Ayuda");
		mnAyuda.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/ayuda.png")));
		menuBar.add(mnAyuda);

		mntmAcercaDe = new JMenuItem("Acerca de Dulce Descanso");
		mntmAcercaDe.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/acercade.png")));
		mntmAcercaDe.addActionListener(this);
		mnAyuda.add(mntmAcercaDe);

		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblFondo = new JLabel("");
		lblFondo.setIcon(new ImageIcon(DulceDescanso.class.getResource("/img/fondo.png")));
		lblFondo.setBounds(0, 0, 1100, 642);
		contentPane.add(lblFondo);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmSalir) {
			actionPerformedMntmSalir(e);
		}
		if (e.getSource() == mntmModificarReajustar) {
			actionPerformedMntmModificarReajustar(e);
		}
		if (e.getSource() == mntmReponerStock) {
			actionPerformedMntmReponerStock(e);
		}
		if (e.getSource() == mntmVender) {
			actionPerformedMntmVender(e);
		}
		if (e.getSource() == mntmVentaCredito) {
			actionPerformedMntmVentaCredito(e);
		}
		if (e.getSource() == mntmCotizar) {
			actionPerformedMntmCotizar(e);
		}
		if (e.getSource() == mntmApartado) {
			actionPerformedMntmApartado(e);
		}
		if (e.getSource() == mntmDelivery) {
			actionPerformedMntmDelivery(e);
		}
		if (e.getSource() == mntmDevoluciones) {
			actionPerformedMntmDevoluciones(e);
		}
		if (e.getSource() == mntmGarantia) {
			actionPerformedMntmGarantia(e);
		}
		if (e.getSource() == mntmComisiones) {
			actionPerformedMntmComisiones(e);
		}
		if (e.getSource() == mntmAcercaDe) {
			actionPerformedMntmAcercaDe(e);
		}
	}

	protected void actionPerformedMntmSalir(ActionEvent e) {
		dispose();
		System.exit(0);
	}

	protected void actionPerformedMntmModificarReajustar(ActionEvent e) {
		DlgModificar d = new DlgModificar();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmReponerStock(ActionEvent e) {
		DlgReponer d = new DlgReponer();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmVender(ActionEvent e) {
		DlgVender d = new DlgVender();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmVentaCredito(ActionEvent e) {
		DlgCredito d = new DlgCredito();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmCotizar(ActionEvent e) {
		DlgCotizar d = new DlgCotizar();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmApartado(ActionEvent e) {
		DlgApartado d = new DlgApartado();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmDelivery(ActionEvent e) {
		DlgDelivery d = new DlgDelivery();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmDevoluciones(ActionEvent e) {
		DlgDevolucion d = new DlgDevolucion();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmGarantia(ActionEvent e) {
		DlgGarantia d = new DlgGarantia();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmComisiones(ActionEvent e) {
		DlgComisiones d = new DlgComisiones();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}

	protected void actionPerformedMntmAcercaDe(ActionEvent e) {
		DlgAcercaDe d = new DlgAcercaDe();
		d.setLocationRelativeTo(this);
		d.setVisible(true);
	}
}
