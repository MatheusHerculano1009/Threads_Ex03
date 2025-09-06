//3) Criar em java um projeto com uma Thread chamada ThreadVetor, que receba um valor
//numérico e vetor como parâmetros. Caso o valor numérico seja par, a thread deve percorrer o
//vetor utilizando uma estrutura for (int i = 0 ; i < vet.length; i++) e contar o tempo para percorrer
//o vetor. Caso o valor numérico seja ímpar, a thread deve percorrer o vetor utilizando uma
//estrutura foreach e contar o tempo para percorrer o vetor. No final, ambas as possibilidades
//devem apresentar o tempo em segundos.
//A operação main deve gerar um vetor de 1000 posições com valores aleatórios de 1 a 100.
//Deve iniciar 2 ThreadVetor e para uma passar o número 1 e o vetor e para a outra, passar o
//número 2 e o mesmo vetor.

package view;

import controller.ThreadVetor;
import java.util.Random;

public class Exercicio03_View {

	public static void main(String[] args) {
		
		Random m = new Random();
		
		int vetor[] = new int[1000];
		for (int i = 0; i < 1000; i++) {
			vetor[i] = m.nextInt(100) + 1;
		}
		
		ThreadVetor t = new ThreadVetor(1, vetor);
		t.start();
		ThreadVetor t2 = new ThreadVetor(2, vetor);
		t2.start();

	}

}
