package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserRegisterDTO;
import com.example.demo.entities.User;
import com.example.demo.services.JwtService;
import com.example.demo.services.UserService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userservice;
	
	@Autowired
	JwtService jwtService;
	
	@Autowired
	AuthenticationManager authManager;
	
	@PostMapping("/register")
	public boolean registerUser(@RequestBody  UserRegisterDTO user) {		
		return userservice.addUser(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody  LoginRequestDTO request) {		
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		
		UserDetails userDetails = (UserDetails)authentication.getPrincipal();
		
		User user = userservice.getUser(request.getUsername());
		
		String token = jwtService.generateToken(userDetails.getUsername());
		
		UserDTO userdto = new UserDTO(user.getUid(),user.getUsername(),user.getFname(),user.getLname(),user.getPhone(),user.getAddress(),user.getStatus(), user.getRole().getRid(),user.getRole().getRname());
		
		LoginResponse response = new LoginResponse(userdto, token);
		
		return ResponseEntity.ok(response);		
	}
	
//	@PostMapping
//	public UserDTO saveUser(@RequestBody User user)
//	{
//		return userservice.saveUser(user);
//	}
//	
	@GetMapping
	public List<UserDTO> getAllUsers()
	{
		return userservice.getAllUsers();
	}
	
	@GetMapping("/{id}")
	public UserDTO getUser(@PathVariable Integer id){

	    return userservice.getUserById(id);

	}
	
	@DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id){

		userservice.deleteUser(id);

        return "User Deleted Successfully";
    }
	
	 @PutMapping("/{id}")
	public UserDTO updateUser(@PathVariable Integer id,@RequestBody UserDTO dto) {

	        return userservice.updateUser(id, dto);

	 }
}
