package matriz;
import java.util.Random;
import java.util.Scanner;

public class JogoCassino {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		
		Random rand = new Random();
		
		String[] simbolos = {
				"🍒", "🍋", "🔔", "💎"
		};
		
		int opcao = 0;

		while(opcao != 2) {
		String s1 = simbolos[rand.nextInt(simbolos.length)];
		String s2 = simbolos[rand.nextInt(simbolos.length)]; 
		String s3 = simbolos[rand.nextInt(simbolos.length)]; 
		
		System.out.println("Girando...");
        System.out.println(s1 + " | " + s2 + " | " + s3);
        
        if(s1.equals(s2) && s2.equals(s3)) {
        	System.out.println("JACKPOT !");
        } else if(s1.equals(s2) || s1.equals(s3) || s2.equals(s3)) {
        	System.out.println("Prêmio Médio");
        } else {
        	System.out.println("Perdeu...");
        }
        System.out.println("Digite 1 para continuar ou 2 para sair ?");
        opcao = sc.nextInt();
		}
		System.out.println("Obrigado por jogar!");
		
	}

}
