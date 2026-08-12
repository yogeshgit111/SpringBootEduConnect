package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserRegisterDTO;
import com.example.demo.entities.Role;
import com.example.demo.entities.User;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	private RoleRepository rolerepo;
	
	@Autowired
	PasswordEncoder encoder;
	
	public boolean addUser(UserRegisterDTO userdto) {		
		Role role = rolerepo.findById(userdto.getRid()).orElseThrow(() ->  new RuntimeException() );
		User user = new User(userdto.getUsername(),encoder.encode(userdto.getPassword()),userdto.getPhone(),userdto.getAddress(),userdto.getFirstname(),userdto.getLastname(),userdto.getStatus(),role);
		try {
			userrepo.save(user);
		  return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	
	public User getUser(String username) {
		return userrepo.findByUsername(username);
	}
	
	public UserDTO saveUser(User user)
	{
		Integer roleId = user.getRole().getRid();
		
		Role role = rolerepo.findById(roleId)
				.orElseThrow(()-> new RuntimeException("Role not found"));
		
		user.setRole(role);
		user.setPassword(encoder.encode(user.getPassword()));
		User savedUser = userrepo.save(user);

		return convertToDTO(savedUser);
		
		//return userrepo.save(user);
	}
	
//	public List<User> getAllUsers()
//	{
//		return userrepo.findAll();
//	}
	
	public List<UserDTO> getAllUsers() {

	    List<User> users = userrepo.findAll();

	    List<UserDTO> dtoList = new ArrayList<>();

	    for(User user : users){

	        dtoList.add(convertToDTO(user));

	    }

	    return dtoList;
	}
	
	public UserDTO getUserById(Integer id){

	    User user = userrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("User Not Found"));

	    return convertToDTO(user);
	}
	
	public void deleteUser(Integer id) {

        User user = userrepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found with ID : " + id));

        userrepo.delete(user);
    }
	
	 
	    public UserDTO updateUser(Integer id, UserDTO dto) {

	        User user = userrepo.findById(id).orElseThrow();

	        user.setUsername(dto.getUsername());
	        user.setFname(dto.getFname());
	        user.setLname(dto.getLname());
	        user.setPhone(dto.getPhone());
	        user.setAddress(dto.getAddress());
	        user.setStatus(dto.getStatus());

	        userrepo.save(user);

	        return convertToDTO(user);

	    }
	
	private UserDTO convertToDTO(User user){

	    UserDTO dto = new UserDTO();

	    dto.setUid(user.getUid());
	    dto.setUsername(user.getUsername());
	    dto.setFname(user.getFname());
	    dto.setLname(user.getLname());
	    dto.setPhone(user.getPhone());
	    dto.setAddress(user.getAddress());
	    dto.setStatus(user.getStatus());
	    
	    dto.setRoleId(user.getRole().getRid());
	    dto.setRoleName(user.getRole().getRname());

	    return dto;
	}
}
