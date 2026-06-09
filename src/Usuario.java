/** PAC DESARROLLO M03B 1S2324
 *  Sigue las especificaciones del enunciado de la pac de Desarrollo
 *  No se puede importar ninguna otra clase, dentro de esta clase.
 *  Obligatorio utilizar esta plantilla
 *  
 */
public class Usuario {
   		//inserta código aquí
	private String nombre;
	private int edad;
	private String DNI;
	
	public Usuario() {
		nombre=null;
		edad=0;
		DNI=null;
	}
	public String getNombre() {return nombre;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public int getEdad() {return edad;}
	public void setEdad(int edad) {this.edad = edad;}
	public String getDNI() {return DNI;}
	public boolean setDNI(String DNI){
		if (DNI.matches("^[0-9]{8}-?[a-z]{1}$")) {
			this.DNI=DNI;
			return true;
		}
		else {		
		return false;
		}
		}			
	public String toString() {return (" Nombre: "+ nombre+ "   Edad: " + edad +"   DNI: "+ DNI);}	
	
}
