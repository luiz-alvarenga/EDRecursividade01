package controller;

public class RecursividadeController {
	
	public RecursividadeController() {
		super();
	}
	
	public int somatoria(int n) {
		// Condição de parada
		if (n < 0) {
			return 0;
		} else {
			// Soma o valor inicial do parâmetro n (9) com "n-1", que são os número naturais anteriores. 
			return n + somatoria(n - 1);
		}		
	}
}
