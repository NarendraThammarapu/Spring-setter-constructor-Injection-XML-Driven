package com.sBeans;



public class ShopingCart {
	private String cartId;
	private double discountpercentage;
	private PaymentGateWay pmgwt;
	
	public ShopingCart(String cartId, PaymentGateWay pmgwt) {
		super();
		this.cartId = cartId;
		this.pmgwt = pmgwt;
	}


	public void setDiscountpercentage(double discountpercentage) {
		this.discountpercentage = discountpercentage;
	}
	
	public void checkout(double rawTotal) {
		System.out.println("----------- Cart Id: "+cartId+" -----------");
		double finalAmount= rawTotal -(rawTotal*(discountpercentage/100));
		System.out.println("Original Amount : "+rawTotal);
		System.out.println("Discount Percentage :"+discountpercentage);
		System.out.println("Final Amount :"+finalAmount);
		pmgwt.processPayment(finalAmount);
	}
	
}
