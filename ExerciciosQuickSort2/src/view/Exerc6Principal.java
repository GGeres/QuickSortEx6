package view;

import java.util.Random;

import controller.QuickSortExerc6;


public class Exerc6Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int tam = 1500;
		int [] vet = new int [tam];
		
		Random random = new Random();
		for(int i = 0; i < tam; i++) {
			vet[i] = random.nextInt(1000);
		}
		
		QuickSortExerc6 timeVet = new QuickSortExerc6();
		timeVet.Exerc6(vet, 0, vet.length - 1);
		
	}

}
