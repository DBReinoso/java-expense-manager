
import java.util.ArrayList;
import java.util.List;
/** PAC DESARROLLO M03B 1S2324
 *  Sigue las especificaciones del enunciado de la pac de Desarrollo
 *  No se puede importar ninguna otra clase, dentro de esta clase.
 *  Obligatorio utilizar esta plantilla
 *  
 */
public class Cuenta {

   	//inserta código aquí
	private double saldo=0;
	private Usuario usuario;
	
	ArrayList<Gasto> gasto = new ArrayList<Gasto>();
	ArrayList<Ingreso> ingresos = new ArrayList<Ingreso>();
	
	
	
	public Cuenta(double saldo,Usuario usuario) {
		this.usuario=usuario;
		this.saldo=saldo;
		this.gasto = new ArrayList<Gasto>();
		this.ingresos = new ArrayList<Ingreso>();
	}
	
	public double getSaldo() {		
		return saldo;}
	public void setSaldo(double saldo) {this.saldo = saldo;}
	public Usuario getUsuario() {return usuario;}
	public void setUsuario(Usuario usuario) {this.usuario = usuario;}
	public double addIngresos(String description, double cantidad) throws GastoException{		
		if(cantidad>=saldo) {
			ingresos.add(new Ingreso(cantidad, description));		
			this.saldo= saldo +cantidad;		
			return saldo;
		}else {return saldo;}
		}
	public double addGastos(String description, double cantidad) {
		if(cantidad<=saldo) {
		gasto.add(new Gasto(cantidad,description));
		this.saldo=saldo - cantidad;
		return saldo;}else 
		{
		return saldo;}
		}
		
	public List<Ingreso> getIngresos(){return new ArrayList<>(ingresos);}
	public List<Gasto> getGastos(){return new ArrayList<>(gasto);}
	public Cuenta() {try{System.out.println(toString());}catch(Exception e){System.out.println("No hay mas ingresos");}}
}
