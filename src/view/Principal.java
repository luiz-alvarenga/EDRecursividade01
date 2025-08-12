package view;

import controller.RecursividadeController;

public class Principal {

	public static void main(String[] args) {
		RecursividadeController m = new RecursividadeController();
		
		int n = 9;
		
		int soma = m.somatoria(n);
		System.out.println(soma);
		
	}

}
