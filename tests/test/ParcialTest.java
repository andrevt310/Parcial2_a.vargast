package test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logica.Parcial;

public class ParcialTest {
	private Parcial parcial;
	
	
	@BeforeEach
	public void setUp() {
		this.parcial = new Parcial();
	}
	
	@Test
	public void cuadraticaTest() throws Exception {
		
		//Prueba con numeros que funcionan
		String resultado1 = parcial.cuadratica(1, 2, -15); 
	    assertEquals("Raiz 1: 3.0 // Raiz 2: -5.0", resultado1);
	    
	    //Raiz negativa
	    Exception e1 = assertThrows(Exception.class, () -> this.parcial.cuadratica(2, 2, 2));
		assertEquals("Dentro de la raiz no puede haber un numero negativo", e1.getMessage());
		
		//Denominador negativo
		Exception e2 = assertThrows(Exception.class, () -> this.parcial.cuadratica(0, 2, 2));
		assertEquals("No se puede dividir entre 0", e2.getMessage());
		
		//b = 0
		Exception e3 = assertThrows(Exception.class, () -> this.parcial.cuadratica(1, 0, 2));
		assertEquals("El término b no puede ser 0", e3.getMessage());
		
		
		//c = 0
		Exception e4 = assertThrows(Exception.class, () -> this.parcial.cuadratica(1, 2, 0));
		assertEquals("El término c no puede ser 0", e4.getMessage());
	    }
	
		
	

}
