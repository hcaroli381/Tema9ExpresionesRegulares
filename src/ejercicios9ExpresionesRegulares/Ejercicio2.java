package ejercicios9ExpresionesRegulares;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ejercicio2 {
	public static String texto = """
			dsdsdsdsdsd
package expresionesRegulares;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//Dada una cadena que contiene código en Java, mostrar el nombre del paquete.
//Dada una cadena que contiene código en Java, mostrar el nombre del paqueteadafdaf.
			""";

	public static void main(String[] args) {
		//Dada una cadena que contiene código en Java, mostrar el nombre del paquete.
		String strCode ="";
		Pattern pattern = Pattern.compile("package\\s\\w+");
		Matcher matcher = pattern.matcher(texto);
		
		
		if (matcher.find()){
			System.out.printf("Start : %d, End : %d\n",matcher.start(),matcher.end());
		System.out.println(texto.substring(matcher.start()+8, matcher.end()));
		}
		
		
		pattern = Pattern.compile("import\\s.+;");
		matcher = pattern.matcher(texto);
		
		while(matcher.find()) {
			System.out.println(texto.substring(matcher.start(), matcher.end()));
		}
		
		pattern = Pattern.compile("//.*\n");
		matcher = pattern.matcher(texto);
		
		while(matcher.find())          {
			System.out.println(texto.substring(matcher.start(), matcher.end()-1));
		}
		
	}

}
