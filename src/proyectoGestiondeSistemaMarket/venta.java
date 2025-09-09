package proyectoGestiondeSistemaMarket;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class venta {
	private int id;                  
	private Date fecha;            
	private List<producto> productos; 
	private cliente cliente;         
	private double calculo;
	public venta(int id, Date fecha, List<producto> productos, proyectoGestiondeSistemaMarket.cliente cliente,
			double total) {
		super();
		this.id = id;
		this.fecha = fecha;
		this.productos = productos;
		this.cliente = cliente;
		this.calculo = 0;
	}
	public int getId() {
		return id;
	}
	public Date getFecha() {
		return fecha;
	}
	public List<producto> getProductos() {
		return productos;
	}
	public cliente getCliente() {
		return cliente;
	}
	public void setCliente(cliente cliente) {
		this.cliente = cliente;
	}
	public double getCalculo() {
		return calculo;
	}
	public void setCalculo(double calculo) {
		this.calculo = calculo;
	}
	
	
}
