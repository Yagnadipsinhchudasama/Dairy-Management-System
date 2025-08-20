package com.example.DairyManagement.entity;

import java.time.LocalDate;
import java.util.*;

import jakarta.persistence.*;

@Entity
@Table(name="milk_sell")
public class MilkSell {
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private int id;

	
		@ManyToOne
	    @JoinColumn(name = "customer_id", nullable = false)
	    private Customer customer;

	    @Column(name = "mtype", nullable = false, length = 10)
	    private String milkType;

	    @Column(name = "weight", nullable = false)
	    private double weightInLiter;
		@Column(name = "price")
	    private double price;

	    @Column(name = "total")
	    private double total;

	    @Column(name = "date")
	    @Temporal(TemporalType.DATE)
	    private Date date;
	    
	    

	    public MilkSell() {
			super();
			this.total=0;
			this.date=new Date();
			this.price = 0;
		}

		public MilkSell(int id, Customer customer, String milkType, double weightInLiter, double price, double total,
	    		Date date) {
				super();
				this.id = id;
				this.customer = customer;
				this.milkType = milkType;
				this.weightInLiter = weightInLiter;
				this.price = price;
				this.total = total;
				this.date = date;
			}

	    public int getId() {
			return id;
		}

		@Override
		public String toString() {
			return "MilkSell [id=" + id + ", customer=" + customer + ", milkType=" + milkType + ", weightInLiter="
					+ weightInLiter + ", price=" + price + ", total=" + total + ", date=" + date + "]";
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

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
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
			if(this.milkType=="cow") {
				this.price=40;
			}
			else {
				this.price=60;
			}
			this.total=this.weightInLiter*this.price;
		}
	
}
