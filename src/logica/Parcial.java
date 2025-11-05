package logica;

public class Parcial {
	
	//Formula cuadratica 
	//x =(-b +/-(raiz(b^2 - 4ac)))/(2a)
	
	public String cuadratica(double a, double b, double c) throws Exception {
		//el denominador (2a) no puede ser 0 por lo que 2 no puede ser 0
		if (a == 0) {
			throw new Exception("No se puede dividir entre 0");
			}
		// se necesita que el termino b exista
		if (b == 0) {
			throw new Exception("El término b no puede ser 0");
			}
		
		// se necesita que el termino c exista
		if (c == 0) {
			throw new Exception("El término c no puede ser 0");
			}
				

		//lo que está dentro de la raiz (b^2 - 4ac) no puede ser negativo porque daría un numero imaginario (i)
		
		double dentro_raiz = Math.pow(b, 2) - (4 * a * c);
		
		if (dentro_raiz < 0) {
			throw new Exception("Dentro de la raiz no puede haber un numero negativo");					
		}		
		
		double x_1 = (-b + Math.sqrt(dentro_raiz))/ (2 * a);
        double x_2 = (-b - Math.sqrt(dentro_raiz))/ (2 * a);
   
        return "Raiz 1: " + x_1 + " // Raiz 2: " + x_2;		
	}
}
	


