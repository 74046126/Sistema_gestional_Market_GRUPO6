package proyectoGestiondeSistemaMarket;

public class producto {

	private int ID;
	private String Nombre;
	private double precio;
	private int stock;
	
	public producto(int id, String nom,double precio,int stock){
		this.ID= id;
		this.Nombre= nom;
		this.precio = precio;
		this.stock= stock;
	}
    public int getID() {
	return ID;
}
	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
public boolean ventita(int cantidad) {
	if(stock>= cantidad) {
		stock-= cantidad;
		return true;
	}
	return false;
}
}
