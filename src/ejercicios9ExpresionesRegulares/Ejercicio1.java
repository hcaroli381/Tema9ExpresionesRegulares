package ejercicios9ExpresionesRegulares;

public class Ejercicio1 {
	public void show() {
		System.out.println("lunes".matches("lunes"));// que la cadena sea exactamente “lunes”.
		System.out.println("HUG".matches("[\\p{Alpha}][\\p{Alpha}][\\p{Alpha}]"));// que la cadena sea de tres letras,
																					// mayúsculas o minúsculas.
		System.out.println("lunes".matches("[^ñxz]{5,}?"));// que la cadena contenga 5 o más caracteres que no sean la
															// ñ, la z ni la x.
		System.out.println("lunes".matches("^[\\D]+?"));// que la cadena no empiece con un número
		System.out.println("lunes".matches("[^bB]+?")); // que la cadena tenga varios caracteres excepto la b.
		System.out.println("678929511".matches("\\d{9,9}?")); // que la cadena sea un número de teléfono.
		System.out.println("Hugo".matches("^[A-Z][\\S]+?")); // que la cadena sea un nombre, es decir, que no tenga
																// espacios, que no sea una cadena vacía y que empiece
																// por mayúsculas.
		System.out.println("A".matches("^[AaEeIiOoUu][^AaEeIiOoUu]?"));// que la cadena empiece con vocal y luego
																		// tenga varias
		// consonantes o ninguna.
		System.out.println("30".matches("^[0-3][\\d]?[\\d]?"));// que la cadena sea menor que 300
	}

	public static void main(String[] args) {
		new Ejercicio1().show();
	}

}
