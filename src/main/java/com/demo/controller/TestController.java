package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.demo.entity.UserInformation;
import com.demo.service.UserService;

@RestController
public class TestController {
	
	@Autowired
	UserService service;
	
	
	
	
	@GetMapping("/user")
	public List<UserInformation> getAllUsers() {
		return service.readUserDetails();
	}
	
	
	
	/*@RequestBody : it is used to convert JSON object i.e., what we are giving in the postman in key,value pair 
	 *  into Userdefined object i.e, UserInformation*/
	@PostMapping("/registration")
	public String registerUser(@RequestBody UserInformation userInformation) {
		 System.out.println(userInformation); 
		service.userRegistrationData(userInformation);
		return "User Data Inserted Success...";
	}
	
	
	/* @PutMapping : used to updation operation
	 *  based on {username} we are updating the {mbno}
	 *  
	 * */
	@PutMapping("/updation/{username}/{mbno}")
	public String updateUser(@PathVariable("username") String name , @PathVariable("mbno") long no) {
		service.updateUserDetails(name, no);
		return "updated successfully.......";
		
	}
	
	
	
	@PutMapping("/updationpage/{useremail}/{gender}")
	public String updateUsergender(@PathVariable("useremail") String email , @PathVariable("gender") String ugender) {
		service.updateUserDetailsByGender(email, ugender);
		return "Updated gender successfully......";
	}
	
	
	
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable("id") int idnum) {
		service.deteleUserDetailsByUsingId(idnum);
		return "Data deleted Successfully....";
	}
	
	
}
