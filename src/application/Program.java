package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.TaxPayer;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<TaxPayer> contList = new ArrayList<>();
		System.out.print("Quantos Contribuintes voc~e vai digitar? ");
		int numCont = sc.nextInt();
		
		for(int i=0; i<numCont; i++) {
			System.out.println("Digite os dados do " +(i+1)+ "º contribuinte: ");
			System.out.print("Renda anual com salário: ");
			double rentSalary = sc.nextDouble();
			
			System.out.print("Renda anual com prestação de serviço: ");
			double rentService = sc.nextDouble();
			
			System.out.print("Renda anual com capital: ");
			double rentCapital = sc.nextDouble();
			
			System.out.print("Gastos Médicos: ");
			double healthSpending = sc.nextDouble();
			
			System.out.print("Gastos Educacionais: ");
			double educationSpending = sc.nextDouble();
			
			System.out.println();
			TaxPayer tp = new TaxPayer(rentSalary, rentService, rentCapital, healthSpending, educationSpending);
			contList.add(tp);
		}
		
		System.out.println();
		int cont = 1;
		for (TaxPayer n : contList) {
			System.out.println("Resumo do "+cont+"º contribuinte: ");
			System.out.println(n);
			System.out.println();
			cont++;
		}
		
		sc.close();
	}

}
