package com.example.DairyManagement.entity;

import jakarta.persistence.*;

@Entity
public class CustomerMonthlyStatement {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "month")
    private int month;

    @Column(name = "year")
    private int year;

    @Column(name = "total_b")
    private double totalForBTypeMilk;

    @Column(name = "total_c")
    private double totalForCTypeMilk;

    @Column(name = "total")
    private double allTotal;
    
    

	public CustomerMonthlyStatement() {
		super();
		this.totalForBTypeMilk=0;
		this.totalForCTypeMilk=0;
		this.allTotal=0;
	}
	

	public CustomerMonthlyStatement(int id, Customer customer, int month, int year, double totalForBTypeMilk,
			double totalForCTypeMilk, double allTotal) {
		super();
		this.id = id;
		this.customer = customer;
		this.month = month;
		this.year = year;
		this.totalForBTypeMilk = totalForBTypeMilk;
		this.totalForCTypeMilk = totalForCTypeMilk;
		this.allTotal = allTotal;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public double getTotalForBTypeMilk() {
		return totalForBTypeMilk;
	}

	public void setTotalForBTypeMilk(double totalForBTypeMilk) {
		this.totalForBTypeMilk = totalForBTypeMilk;
	}

	public double getTotalForCTypeMilk() {
		return totalForCTypeMilk;
	}

	public void setTotalForCTypeMilk(double totalForCTypeMilk) {	
		this.totalForCTypeMilk = totalForCTypeMilk;
	}

	public double getAllTotal() {
		return allTotal;
	}

	public void setAllTotal(double allTotal) {
		this.allTotal = allTotal;
	}

}
