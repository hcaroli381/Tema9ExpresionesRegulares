package ejercicios9ExpresionesRegulares;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ejercicio6 {
	public void show() {
		String text = "Ecuaciones de primer grado con una incógnita. Veamos algunos ejemplos válidos y no válidos: \r\n"
				+ "\r\n" + "\r\n" + "Ejercicio1: x=3+13\r\n" + "\r\n" + "\r\n" + "Ejercicio2: 8+70=x\r\n" + "\r\n"
				+ "\r\n" + "Ejercicio3: 2-x=x-8\r\n" + "\r\n" + "\r\n" + "Ejercicio4: x-1+x+3=2+x+8-x\r\n" + "\r\n"
				+ "\r\n" + "Ejercicio5: 4+x-3-x+1+x=x+x+x-1-1\r\n" + "\r\n" + "\r\n" + "No vale: ++x-3=x+6\r\n" + "\r\n"
				+ "\r\n" + "No vale: x++5=8+x\r\n" + "\r\n" + "\r\n" + "No vale: x=--x\r\n" + "\r\n" + "\r\n"
				+ "No vale: 3-1+x=-4+6--x";

		Pattern p = Pattern.compile("");
		Matcher m = p.matcher(text);
	}

	public boolean validar(String text) {
		if (text.contains("++") || text.contains("--")) {
			return false;
		} else {
			return true;
		}
	}

	public int resolver(String ecuacion) {

	}

	public static void main(String[] args) {

	}

}
