package ejercicios9ExpresionesRegulares;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ejercicio1 {

	public static void main(String[] args) {
		//Dada una cadena que contiene código en Java, reemplazar los int por byte y los double por float. 
		String strCode = "int var1 = 0\n"
				+ "int var2 = 1\n"
				+ "double d1 = 0.1\n"
				+ "double d2 = 1.1\n";
		
		System.out.println(strCode);
		Pattern patternInt = Pattern.compile("int");
		Matcher matcherInt = patternInt.matcher(strCode);
	
		String strReplace = matcherInt.replaceAll("byte");
		System.out.println(strReplace);
		
		
		Pattern patternDouble = Pattern.compile("double");
		Matcher matcherDouble= patternDouble.matcher(strReplace);
		

		String strFinal = matcherDouble.replaceAll("float");
		System.out.println(strFinal);
		System.out.println(strCode.replaceAll("int", "byte").replaceAll("double", "float"));
		
	}

}
