
public class Dinero {
   	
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
