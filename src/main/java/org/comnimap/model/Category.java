package org.comnimap.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Category")
public class Category {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private int cid;
	@Column(name="cname")
	private String cname;
	
	@OneToMany(mappedBy="cat",cascade=CascadeType.ALL)
	private List<Product>prod=new ArrayList<>();
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public Category() {
		
	}
	public Category(String cname) {
		super();
		this.cname = cname;
	}
	@Override
	public String toString() {
		return "Category [cid=" + cid + ", cname=" + cname + "]";
	}
	
	public List<Product> getProd(){
		return prod;
	}
	public void setProd(List<Product>prod)
	{
		this.prod=prod;
	}
	
}
