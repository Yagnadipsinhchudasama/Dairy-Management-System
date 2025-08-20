package com.example.DairyManagement.entity;

import java.time.LocalDate;
import java.util.*;

import jakarta.persistence.*;

@Entity
@Table(name="milk_purchase")
public class MilkPurchase {
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name="id")
	    private int id;

	    @ManyToOne
	    @JoinColumn(name = "customer_id", nullable = false)
	    private Customer customer;
	    
	    @Column(name="mtype",nullable = false)
	    private String milkType;
	    
	    @Column(name="weight",nullable = false)
	    private double weightInLiter;
	    
	    @Column(name="fate",nullable = false)
	    private double fate;
	    
	    
	    @Column(name="date")
	    @Temporal(TemporalType.DATE)
	    private Date date;
	    
		@Column(name="price")
	    private double pricePerLiter;
	    
	    @Column(name="total")
	    private double total;
	    
	  
	    
	    
	    
	    
	    public MilkPurchase() {
	    	super();
	    	this.total=0;
	    	this.weightInLiter=0;
	    	this.date = new Date();
		}
	    

		public MilkPurchase(int id, Customer customer, String milkType, double weightInLiter, double fate,
				double pricePerLiter, double total, Date date) {
			super();
			this.id = id;
			this.customer = customer;
			this.milkType = milkType;
			this.weightInLiter = weightInLiter;
			this.fate = fate;
			this.pricePerLiter = pricePerLiter;
			this.total = total;
			this.date = date;
		}


		public int  getId() {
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

		public String getMilkType() {
			return milkType;
		}

		public void setMilkType(String milkType) {
			this.milkType = milkType;
		}

		public double getWeightInLiter() {
			return weightInLiter;
		}

		public void setWeightInLiter(double weightInLiter) {
			this.weightInLiter = weightInLiter;
		}

		public double getFate() {
			return fate;
		}

		public void setFate(double fate) {
			this.fate = fate;
		}

		public double getPricePerLiter() {
			return pricePerLiter;
		}

		public void setPricePerLiter(double pricePerLiter) {
			this.pricePerLiter = pricePerLiter;
		}

		public double getTotal() {
			return total;
		}

		public void setTotal(double total) {
			this.total = total;
		}

		public Date getDate() {
			return date;
		}

		public void setDate(Date date) {
			this.date = date;
		}
		
		public void calculatetotal()
		{
			if(this.milkType=="cow")
			{
				this.pricePerLiter=40+40*(this.fate/10);
			}
			else {
				this.pricePerLiter=70+70*(this.fate/10);
			}
			
			this.total=this.pricePerLiter*this.weightInLiter;
		}
}
