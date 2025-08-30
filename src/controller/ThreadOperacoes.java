package controller;

public class ThreadOperacoes extends Thread{

	private int[] vet;
	private int linha;

	public ThreadOperacoes(int[] vet, int linha) {
		this.vet = vet;
		this.linha = linha;
	}
	
	@Override
	public void run() {
		somaLinhas();
	}
	
	private void somaLinhas() {
		int soma = 0;
		for (int i : vet) {
			soma = soma + i;
		}
		System.out.println("Soma da linha " + (linha+1) + ": " + soma);
	}
}
