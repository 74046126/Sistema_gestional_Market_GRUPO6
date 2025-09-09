package proyectoGestiondeSistemaMarket;

public class cliente {
private int ID;
private String Name;
private int dni;
public cliente(int id, String name, int dni) {
	this.ID = id;
	this.Name= name;
	this.dni = dni;
}
public int getID() {
	return ID;
}
public String getName() {
	return Name;
}
public void setName(String name) {
	Name = name;
}
public int getDni() {
	return dni;
}
public void setDni(int dni) {
	this.dni = dni;
}

}

