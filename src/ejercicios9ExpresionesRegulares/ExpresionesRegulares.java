package ejercicios9ExpresionesRegulares;

public class ExpresionesRegulares {

	public static void main(String[] args) {
		String ar1 []= {"4","10","111","30","200","300","301"};
		String re = "\\d{1,2}|^[0-2]\\d{2}";
		
		for (int i = 0; i<ar1.length;i++) {
			System.out.print(ar1[i]);
			System.out.println(ar1[i].matches(re));
		}
		
	}

}
