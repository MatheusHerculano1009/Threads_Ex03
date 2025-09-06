package controller;

public class ThreadVetor extends Thread {
	
	int n;
	int vetor[] = new int[1000];

	public ThreadVetor(int n, int vetor[]) {
		this.n = n;
		this.vetor = vetor;
	}
	
	public void run() {
		if (n % 2 == 0) {
			double inicio = System.nanoTime();
			for (int i = 0; i < vetor.length; i++) {
				System.out.print("");
			}
			double fim = System.nanoTime();
			double total = (fim - inicio) / Math.pow(10, 9);
			System.out.println("Tempo opcao " +n+ ": " +total+ "s");
		}
		else {
			double inicio2 = System.nanoTime();
			for (int valor: vetor) {
				System.out.print("");
			}
			double fim2 = System.nanoTime();
			double total2 = (fim2 - inicio2) / Math.pow(10, 9);
			System.out.println("Tempo opcao " +n+ ": " +total2+ "s");
		}

	}
	
}

