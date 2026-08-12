package com.example.demo.dto;

public class UserDTO {
	
	private Integer uid;
    private String username;
    private String fname;
    private String lname;
    private String phone;
    private String address;
    private Boolean status;
    private Integer roleId;
    private String roleName;
    
    
	public UserDTO() {
		super();
		// TODO Auto-generated constructor stub
	}


	public UserDTO(Integer uid, String username, String fname, String lname, String phone, String address,
			Boolean status, Integer roleId, String roleName) {
		super();
		this.uid = uid;
		this.username = username;
		this.fname = fname;
		this.lname = lname;
		this.phone = phone;
		this.address = address;
		this.status = status;
		this.roleId = roleId;
		this.roleName = roleName;
	}


	public Integer getUid() {
		return uid;
	}


	public void setUid(Integer uid) {
		this.uid = uid;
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


	public Integer getRoleId() {
		return roleId;
	}


	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}


	public String getRoleName() {
		return roleName;
	}


	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	
    
    
}
