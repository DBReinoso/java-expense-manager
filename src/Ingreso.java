
public class Ingreso extends Dinero{
   	
	public Ingreso(double ingreso, String description) {
		super.dinero=ingreso;
		super.description=description;
	}
	public String toString() {
		return "Ingreso: "+ dinero + " Descripcion: "+ description;
	}
}
