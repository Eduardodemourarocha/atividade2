/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	     
	 Scanner entrada = new Scanner(System.in);
	 
	 // entrada de dados
	 
	 System.out.print("Digite a temperatura em graus celsius");
	 Double celsius = entrada.nextDouble();
	 
	 // processamento
	 Double fahrenheit = (celsius * 9 / 5) * 32;
	 Double kelvin = celsius * 273.15;
	 
	 //saidas
	 
	 System.out.println("\n=== conversao de temperatura ===");
	 System.out.printf("temperatura em celsius: %.2f  'c%n'",celsius);
	 System.out.printf("temperatura em fahrenheit: %.2f 'f%n", fahrenheit);
	 System.out.printf("temperatua em kelvin: %.2f 'k%n",kelvin);
	 
	    
	    
	    
	    
	    
		
	}
}