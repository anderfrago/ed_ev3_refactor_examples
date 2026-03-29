package org.cuatrovientos.ed;

public class Bill {
	Customer customer;
	Order order;
	
	public Customer getCustomer(){
		return this.customer;
	}
	public float getTotal() {
		return order.calculateTotal();
	}
}
