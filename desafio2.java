package aulademarço;

import java.util.Scanner;

public class desafio2 {
	
	public static void main(String[] args) {
		
	int dia; 
	
	Scanner ler = new Scanner(System.in); 
	
	System.out.println("informe o dia da semana");
	dia = ler.nextInt();
	
	if (dia == 1) {
		System.out.println("domingo");
	} else if ( dia == 2) { 
		System.out.println("segunda");
	} else if (dia == 3) {
		System.out.println("terça");
	} else if (dia == 4) {
		System.out.println("quarta");
	} else if (dia == 5) {
		System.out.println("quinta");
	} else if (dia == 6) {
		System.out.println("sexta");
	} else if (dia == 7) {
		System.out.println("sabado");
	} else {
		System.out.println("dia inválido");
		
	}
	}
	}


