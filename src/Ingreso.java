/** PAC DESARROLLO M03B 1S2324
 *  Sigue las especificaciones del enunciado de la pac de Desarrollo
 *  No se puede importar ninguna clase, dentro de esta clase.
 *  Obligatorio utilizar esta plantilla
 *  
 */
public class Ingreso extends Dinero{
   	//inserta código aquí
	public Ingreso(double ingreso, String description) {
		super.dinero=ingreso;
		super.description=description;
	}
	public String toString() {
		return "Ingreso: "+ dinero + " Descripcion: "+ description;
	}
}
