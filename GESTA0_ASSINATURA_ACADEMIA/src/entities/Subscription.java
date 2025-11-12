package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import entites.service.PaymentService;

public class Subscription {

	private String studantName;
	private LocalDate startDate;
	private Integer months;
	private Double monthValue;
	private PaymentService paymentService;
	
	 private List <Installment >  installments = new ArrayList<>();
	
	public Subscription() {
	}

	public Subscription(String studantName, LocalDate startDate, Integer months, Double monthValue, PaymentService paymentService) {
		this.studantName = studantName;
		this.startDate = startDate;
		this.months = months;
		this.monthValue = monthValue;
		this.paymentService = paymentService;
	}



	public String getStudantName() {
		return studantName;
	}

	public void setStudantName(String studantName) {
		this.studantName = studantName;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public Integer getMonths() {
		return months;
	}

	public void setMonths(Integer months) {
		this.months = months;
	}

	public Double getMonthValue() {
		return monthValue;
	}

	public void setMonthValue(Double monthValue) {
		this.monthValue = monthValue;
	}
	
	public void addInstallment(Installment installment) {
		installments.add(installment);
		
	}
	
	public List<Installment> getInstallment() {
		return installments;
		
	}
	 public String toString() {
		 	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyy");
	        StringBuilder sb = new StringBuilder();
	        sb.append("Aluno: ").append(studantName).append("\n");	
	        sb.append("Data de início: ").append(startDate.format(fmt)).append("\n");
	        sb.append("Plano: ").append(months).append(" meses\n");
	        sb.append("Valor mensal: R$ ").append(String.format("%.2f", monthValue)).append("\n");
	        sb.append("Parcelas:\n");

	        for (Installment i : installments) {
	            sb.append(i).append("\n");
	        }

	        return sb.toString();
	    }
}
