package entites.service;

import java.time.LocalDate;

import entities.Installment;
import entities.Subscription;

public class SubscriptionService {

	private PaymentService paymentService;
	
	public SubscriptionService(PaymentService paymentService) {
	    this.paymentService = paymentService;
	}
	
	public void processSubscription(Subscription sub) {
	
		double monthValue = sub.getMonthValue();
		LocalDate startDate = sub.getStartDate();
		int months = sub.getMonths();
		
		for (int i = 1; i<= months; i++) {
			double installmentValue = paymentService.calculateInstallment(monthValue, i);
			LocalDate dueDate = startDate.plusMonths(i);
			Installment installment = new Installment(dueDate, installmentValue);
			
			sub.addInstallment(installment);

			
		}
	}
}
