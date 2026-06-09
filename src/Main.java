import java.util.Scanner;
/** PAC DESARROLLO M03B 1S2324
 *  Sigue las especificaciones del enunciado de la pac de Desarrollo
 *  No se puede importar ninguna otra clase, dentro de esta clase.
 *  Obligatorio utilizar esta plantilla
 *  
 *  
 *  
 */
public class Main {

    


	public static void main(String[] args) {
    	//inserta código aquí
    	Scanner sc = new Scanner(System.in); 
    	
    	Usuario usuario= LeerUsuario();	    	
    	String escaneo;
    	boolean menu=true;
    	
		
		
    	
    	do{    		
    		try{System.out.println("Introduzca un nombre :");    						
    			
    			usuario.setNombre(sc.nextLine());
    			break;
    			}catch(Exception error){
    				System.out.println("Por favor introduce un nombre valido");    				
    			} 
    	}while(true);
    	
    	do {
    		
    		try{System.out.println("Introduzca una edad :"); 
    		usuario.setEdad(Integer.parseInt(sc.nextLine()));    			
    			break;
    			}catch(Exception error){
    				System.out.println("Por favor introduce una edad valida");    				
    			} 
    	}while(true);
    	
    	do {
    		try{System.out.println("Introduzca un DNI :");     	    
    	    	escaneo = sc.nextLine();
    			if(true == usuario.setDNI(escaneo)) {
    				break;
    				}
    			else{
    				System.out.println("Por favor valido");
    				continue;
    				}
    		}catch(Exception error) {
    	    	System.out.println("Por favor introduce un DNI valido");
    	    	}   	    	   	
    		}while(true);
    	
    	
    	System.out.println("Cuenta registrada correctamente :");
    	System.out.println(usuario.toString());
    	
    	Cuenta cuenta= new Cuenta();
    	do {
    		try {
    		mostrarMenu();
    		int control;
    		control =sc.nextInt();
    		
    		if(control ==1) {
    			do{
    				try {addGastos(cuenta); 
    				break;
    				}catch(GastoException e) {};
    			}while(true);
    		}
    		if(control==2) {
    			try {addIngresos(cuenta);    			
    			}catch(Exception e) {System.out.println("por favor introduce un Ingreso valido"); }
    		}
    		if(control==3) {    			
    			try {imprimirGastos(cuenta);     				
    			}catch(Exception e) {System.out.println("error al mostrar gastos");}    			
    		}
    		if(control==4) {
    			try {imprimirIngresos(cuenta);    			
    			}catch(Exception e) {System.out.println("error al mostrar los ingresos");}
    		}
    		if(control==5) {
    			 
    			try {System.out.println("El saldo de su cuenta es: "+cuenta.getSaldo());}catch(Exception e) {System.out.println("error al mostrar el saldo");}
    		   			
    		}
    		if(control==0) {
    			menu=false;    			
    			break;
    		}
    		
    		}catch(Exception e){System.out.println("Por favor introduce un valor correcto");};
    	
    	}while (menu==true);
    	sc.close();
    	System.out.println("Fin del programa."); 
    	System.out.println("Gracias por utilizar la aplicación de M03B en el curso 1s2324."); 
    	
    }




/**** Mostrar las distintas opciones validas del Menu de Opciones ****/
    public static void mostrarMenu(){
    	//inserta código aquí
    	System.out.println("Realiza una nueva acción");
    	System.out.println("1 Introduce un nuevo gasto");
    	System.out.println("2 Introduce un nuevo ingreso");
    	System.out.println("3 Mostrar gastos");
    	System.out.println("4 Mostrar ingresos");
    	System.out.println("5 Mostrar saldo");
    	System.out.println("0 Salir");    	
    }

    
/**** Función que lee por teclado los datos del usuario y los devuelve como un objeto de tipo Usuario. ****/
    private static Usuario LeerUsuario(){
    	
    	Usuario usuario = new Usuario();
      	
    	
    	//inserta código aquí
   
        return usuario;
    }

    
/**** Funcion que lee por teclado un ingreso, lo agrega a la lista de ingresos y muestra mensaje 
 * @throws GastoException ****/
    private static void addIngresos(Cuenta cuenta) throws GastoException{

    	Scanner sc = new Scanner(System.in);
    	System.out.println("Por favor introduce el concepto del nuevo ingreso");
    	String concepto= sc.nextLine();
    	System.out.println("por favor introduce el valor del ingreso");
    	double valor = Double.parseDouble(sc.nextLine());
    	cuenta.addIngresos(concepto, valor);
    	System.out.println("Ingreso realizado correctamente ");
    	
    }

    
/**** Muestra por pantalla el listado de ingresos ****/
    private static void imprimirIngresos(Cuenta cuenta){
        	
    	    		
			System.out.println("Sus ingresos son: " + cuenta.getIngresos());
    	
        }
    	
    

/**** Funcion que lee por teclado un Gasto y lo agrega a la lista de gastos  y muestra mensaje 
 * @throws GastoException ****/
    private static void addGastos(Cuenta cuenta) throws GastoException{
    	
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Por favor introduce el concepto del nuevo gasto");
    	String concepto= sc.nextLine();
    	System.out.println("por favor introduce el valor del gasto");
    	double valor = Double.parseDouble(sc.nextLine());
    	cuenta.addGastos(concepto, valor);
    	 
    }
    

/**** Muestra por pantalla el listado de gastos ****/
    private static void imprimirGastos(Cuenta cuenta){
       
    	System.out.println("Sus gastos son: " + cuenta.getGastos());
    }
}
