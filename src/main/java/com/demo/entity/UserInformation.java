package com.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "user_information")
public class UserInformation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)// Auto Increment od the id
	private int id;
	
	@Column(nullable = false)  // Ensures field cannot be null
	private String username;

	@Column(unique = true, nullable = false)
	private String useremail;
	
	@Column( nullable = false)
	private String userpassword;
	
	@Column(unique = true, nullable = false)
	private long mbno;
	
	private String address;
	
	private String gender;
	
	public UserInformation() {
		
	}
	
	public UserInformation(int id, String username, String useremail, String userpassword, long mbno, String address,
			String gender) {
		super();
		this.id = id;
		this.username = username;
		this.useremail = useremail;
		this.userpassword = userpassword;
		this.mbno = mbno;
		this.address = address;
		this.gender = gender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getUserpassword() {
		return userpassword;
	}
	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}
	public long getMbno() {
		return mbno;
	}
	public void setMbno(long mbno) {
		this.mbno = mbno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	@Override
	public String toString() {
		return "UserInformation [id=" + id + ", username=" + username + ", useremail=" + useremail + ", userpassword="
				+ userpassword + ", mbno=" + mbno + ", address=" + address + ", gender=" + gender + "]";
	}
	
}
