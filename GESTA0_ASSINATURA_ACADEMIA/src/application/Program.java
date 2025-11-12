package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entites.service.DefaultPaymentService;
import entites.service.SubscriptionService;
import entities.Subscription;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		
		System.out.println("------------------------------------");
		System.out.println("-------- ACADEMIA DO SIX -----------");
		System.out.println("------------------------------------");
		
		System.out.print("Digite seu nome: ");
		String studantName = sc.nextLine();
		System.out.print("Data de Inicio: ");
		LocalDate startDate = LocalDate.parse(sc.nextLine(), fmt);
		System.out.print("Valor Mensal: ");
		double monthValue = sc.nextDouble();
		
			System.out.println(" ");
			System.out.println("Selecione o plano:");
	        System.out.println("1 - Mensal");
	        System.out.println("2 - Trimestral");
	        System.out.println("3 - Anual");
	        System.out.print("Opção: ");
	        int opcao = sc.nextInt();

	        int months = switch (opcao) {
	            case 1 -> 1;
	            case 2 -> 3;
	            case 3 -> 12;
	            default -> {
	                System.out.println("Opção inválida.");
	                yield 0;
	            }
	        };

	        if (months == 0) {
	            System.out.println("Encerrando...");
	            sc.close();
	            return;
	        }
	        System.out.println(" ");
	        
	        System.out.println("Plano escolhido: " + months + " meses");
		
		
	        Subscription subs = new Subscription(studantName, startDate, months, monthValue, new DefaultPaymentService());
	        
	        SubscriptionService subService = new SubscriptionService(new DefaultPaymentService());
	        
	        subService.processSubscription(subs);
	        
	       System.out.println(" ");
	       System.out.println(subs);
	        
	        
		 sc.close();
	}

}
