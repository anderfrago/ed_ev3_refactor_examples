package org.cuatrovientos.ed;

public class Discount {
	Bill bill;
	
	public boolean applyDiscount() {
		if (bill.getCustomer().getAge() < 25 && bill.getCustomer().isUnemployed() && bill.getTotal() * 0.5 < 100) {
			return true;
		} else {
			return false;
		}
	}

}
