package controller;

import java.util.Arrays;

import gjgeres.BubbleSort;
import gjgeres.MergeSort;
import gjgeres.QuickSort;

public class QuickSortExerc6 {

	public QuickSortExerc6() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void Exerc6(int [] vet, int inicio, int fim) {
		QuickSort qSort = new QuickSort();
		MergeSort mSort = new MergeSort();
		BubbleSort bSort = new BubbleSort();
		
		
		int [] ordQ = Arrays.copyOf(vet, vet.length);
		int [] ordM = Arrays.copyOf(vet, vet.length);
		int [] ordB = Arrays.copyOf(vet, vet.length);
		
		
		
		
		long qInicio = System.nanoTime();
		qSort.quickSort(ordQ, inicio, ordQ.length - 1);
		long qFim = System.nanoTime();
		
		long mInicio = System.nanoTime();
		mSort.mergeSort(ordM, inicio, ordM.length - 1);
		long mFim = System.nanoTime();
		
		long bInicio = System.nanoTime();
		bSort.bubbleSort(ordB);
		long bFim = System.nanoTime();
		
		
		
		System.out.println("Tempo Ordenação BubbleSort: "+(bFim - bInicio)/1000000+" ms" );
		System.out.println("Tempo Ordenação MergeSort: "+(mFim - mInicio)/1000000+" ms");
		System.out.println("Tempo Ordenação QuickSort: "+(qFim - qInicio)/1000000+" ms");
	}
	
	
}
