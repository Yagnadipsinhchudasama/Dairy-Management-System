package com.example.DairyManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name="customer")
public class Customer {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 	@Column(name="id")
	    private int  id;
	 	
	 	@Column(name="name")
	    private String name;
	 	
	 	@Column(name="phno")
	    private String phno;
	 	
	 	@Column(name="address")
	    private String address;
	 	
		public Customer(int id, String name, String phno, String address) {
			super();
			this.id = id;
			this.name = name;
			this.phno = phno;
			this.address = address;
		}
		public Customer() {
			super();
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getPhno() {
			return phno;
		}
		public void setPhno(String phno) {
			this.phno = phno;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		@Override
		public String toString() {
			return "Customer [id=" + id + ", name=" + name + ", phno=" + phno + ", address=" + address + "]";
		}
	    
	    
}
