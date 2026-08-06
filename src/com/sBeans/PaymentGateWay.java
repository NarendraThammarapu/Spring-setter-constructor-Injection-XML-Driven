package com.sBeans;

public class PaymentGateWay {
	private String providerName;
	
	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

	public void processPayment(double amount) {
		System.out.println("Processing payment of "+amount+" via "+providerName+"...");
	}
}
