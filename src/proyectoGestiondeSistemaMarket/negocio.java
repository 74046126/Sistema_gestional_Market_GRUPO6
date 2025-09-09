package proyectoGestiondeSistemaMarket;
import java.util.ArrayList;
import java.util.List;

public class negocio {
private String nameNegocio;
private List<producto> productos;
private List<cliente> cliente;
public negocio(String nombre, List<producto> productos, List<proyectoGestiondeSistemaMarket.cliente> cliente) {
	super();
	this.nameNegocio = nombre;
	this.productos = new ArrayList<>();
	this.cliente = new ArrayList<>();
}
public String getNombre() {
	return nameNegocio;
}
public void setNombre(String nombre) {
	this.nameNegocio = nombre;
}
public List<producto> getProductos() {
	return productos;
}
public List<cliente> getCliente() {
	return cliente;
}

public void Registro1(producto p) {
	productos.add(p);
}
public void Registro2(cliente c) {
	cliente.add(c);
}

}
