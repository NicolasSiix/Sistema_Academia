package entites.service;

public class DefaultPaymentService  implements PaymentService {
	

	public double calculateInstallment(double amount, int monthNumber) {
		
		double juros = amount * 0.008 * monthNumber;
		double valorComJuros = amount + juros;
		
		double taxa = valorComJuros * 0.015;
		double valorFinal = valorComJuros + taxa;
		
		return valorFinal;
		
		}
	
		
	}
	





