package com.example.demo.dto;

import java.util.Date;

public class TeacherDTO {

	private Integer tid;
	
    private String username;

    private String fname;

    private String lname;

    private String phone;

    private String address;

    private Boolean status;

    private Integer rid;

    private Date doj;

    private String gender;

    private String qualification;

    private Date dob;

    private String designation;
    
    private Integer uid;

	public TeacherDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TeacherDTO(Integer tid, String username, String fname, String lname, String phone, String address,
			Boolean status, Integer rid, Date doj, String gender, String qualification, Date dob, String designation,
			Integer uid) {
		super();
		this.tid = tid;
		this.username = username;
		this.fname = fname;
		this.lname = lname;
		this.phone = phone;
		this.address = address;
		this.status = status;
		this.rid = rid;
		this.doj = doj;
		this.gender = gender;
		this.qualification = qualification;
		this.dob = dob;
		this.designation = designation;
		this.uid = uid;
	}

	public Integer getTid() {
		return tid;
	}

	public void setTid(Integer tid) {
		this.tid = tid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Integer getRid() {
		return rid;
	}

	public void setRid(Integer rid) {
		this.rid = rid;
	}

	public Date getDoj() {
		return doj;
	}

	public void setDoj(Date doj) {
		this.doj = doj;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}
    
    
}
