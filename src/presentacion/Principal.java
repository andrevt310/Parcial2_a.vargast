package presentacion;

import logica.Parcial;

public class Principal {
	
	public static void main(String[] args) throws Exception {
		Parcial parcial = new Parcial();
		System.out.println(parcial.cuadratica(2, 10, 2));
		System.out.println(parcial.cuadratica(10, 44, 2));
		System.out.println(parcial.cuadratica(1, 2, -15));
		
	}
}
