package proyectoGestiondeSistemaMarket;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;

public class v1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JTextField txtnombre;
	private JTextField txtprecio;
	private JTextField txtstock;
	private JTextField txtname;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JTextField txtDNI;
	private JLabel lblNewLabel_5;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTable tablaproductos;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					v1 frame = new v1();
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
	public v1() {
		getContentPane().setLayout(null);
		setTitle("Sistema de Gestion - Bodega");
		setSize(600,400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 401, 293);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("Gestion de Cliente/Productos");
		lblNewLabel.setBounds(10, 10, 149, 13);
		contentPane.add(lblNewLabel);
		
		txtnombre = new JTextField();
		txtnombre.setBounds(87, 33, 96, 19);
		contentPane.add(txtnombre);
		txtnombre.setColumns(10);
		
		txtprecio = new JTextField();
		txtprecio.setBounds(87, 62, 96, 19);
		contentPane.add(txtprecio);
		txtprecio.setColumns(10);
		
		txtstock = new JTextField();
		txtstock.setBounds(87, 91, 96, 19);
		contentPane.add(txtstock);
		txtstock.setColumns(10);
		
		txtname = new JTextField();
		txtname.setBounds(268, 33, 96, 19);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setBounds(20, 36, 45, 13);
		contentPane.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Precio:");
		lblNewLabel_2.setBounds(20, 65, 45, 13);
		contentPane.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Stock:");
		lblNewLabel_3.setBounds(20, 94, 45, 13);
		contentPane.add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Nombre:");
		lblNewLabel_4.setBounds(202, 36, 45, 13);
		contentPane.add(lblNewLabel_4);
		
		txtDNI = new JTextField();
		txtDNI.setBounds(268, 62, 96, 19);
		contentPane.add(txtDNI);
		txtDNI.setColumns(10);
		
		lblNewLabel_5 = new JLabel("DNI:");
		lblNewLabel_5.setBounds(202, 65, 45, 13);
		contentPane.add(lblNewLabel_5);
		
		btnNewButton = new JButton("REGISTRAR PRODUCTO");
		btnNewButton.setBounds(10, 120, 173, 21);
		contentPane.add(btnNewButton);
		
		btnNewButton_1 = new JButton("REGISTAR CLIENTE");
		btnNewButton_1.setBounds(212, 90, 139, 21);
		contentPane.add(btnNewButton_1);
		
		tablaproductos = new JTable();
		tablaproductos.setBounds(10, 151, 367, 95);
		contentPane.add(tablaproductos);

	}
}
