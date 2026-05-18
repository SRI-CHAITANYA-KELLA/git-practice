package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demo.DAO.UserDAO;
import com.demo.entity.UserInformation;

/* In Service layer the Validations will be done
 * 
 * @Service: it's used: On classes that hold business logic and call the DAO/repository layer.
 * 
 * */
@Service
public class UserService {
	@Autowired
	UserDAO userDAO;
	
	public UserInformation userRegistrationData(UserInformation userInformation) {
		
		return userDAO.insertUserInfoDetails(userInformation);
	}
	
	
	/*---------------------------UPDATION OPERATION----------------------------------*/
	public void updateUserDetails(String name,long no) {
		List<UserInformation> list = userDAO.findUserNames(name);
		if(list != null) {
			for (UserInformation userInformation : list) {
				userInformation.setMbno(no);
			}
			
			userDAO.updateMbnoByUsingUsername(list);
		}
	}
	
	
	public UserInformation updateUserDetailsByGender(String email, String ugender) {
		UserInformation userInformation = userDAO.findByEmail(email);
		// updated in the object 
		userInformation.setGender(ugender);
		// then call the method which is present in DAO
		return userDAO.updateGenderByUsingUseremail(userInformation);
	}
	
	
	/*---------------------------DELETION OPERATION----------------------------------*/
	
	public void deteleUserDetailsByUsingId(int idnum) {
		 userDAO.deleteUserInfoDetails(idnum);
		
	}
	
	
	/*---------------------------READ ALL DATA OPERATION----------------------------------*/
	public List<UserInformation> readUserDetails() {
		return userDAO.selectAllDetails();
		
	}
	
}
