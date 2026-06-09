/** PAC DESARROLLO M03B 1S2324
 *  Sigue las especificaciones del enunciado de la pac de Desarrollo
 *  No se puede importar ninguna clase, dentro de esta clase.
 *  Obligatorio utilizar esta plantilla
 *  
 */
public class Dinero {
   	//inserta código aquí
	protected double dinero;
	protected String description;
	
	public Dinero() {
		dinero=0.00;
		description=null;
	};
	public double getDinero() {return dinero;}
	public void setDinero(double dinero) {this.dinero = dinero;}
	public String getDesciption() {return description;}
	public void setDescription(String description) {this.description = description;}
}
