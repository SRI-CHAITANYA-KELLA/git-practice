package com.demo.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;   
import org.springframework.stereotype.Service;

import com.demo.entity.UserInformation;
import com.demo.repository.UserRepository;
/*In this package we use sql queries
 *  Data Access Object (DAO).
 * @Repository ->it's used: On classes that directly interact with the database (usually call JPA, Hibernate, or JDBC).
 * */
@Service
public class UserDAO {
	@Autowired
	UserRepository userRepository;
	// we use for inserting the data into data base we use save()
	public  UserInformation insertUserInfoDetails(UserInformation userInformation) {
		return userRepository.save(userInformation);
	}

	/*-----------------------------------------------------------------------------------------*/
	//we use for Updation the data into data base we use save()
	
	// findUserNames -> updateMbnoByUsingUsername
	public List<UserInformation> updateMbnoByUsingUsername(List<UserInformation> userInformation) {
		return userRepository.saveAll(userInformation);
	}
	public List<UserInformation> findUserNames(String name){
		return userRepository.findByUsername(name);
	}
	
	// findByEmail -> updateGenderByUsingUseremail
	public UserInformation updateGenderByUsingUseremail(UserInformation userInformations) {
		// TODO Auto-generated method stub
		return userRepository.save(userInformations);
	}
	public UserInformation findByEmail(String email) {
		return userRepository.findByUseremail(email);
	}
	
	/*-----------------------------------------------------------------------------------------*/
	
	/*to delete the data from the data base we use delete()*/
	public void deleteUserInfoDetails(int idnum) {
		userRepository.deleteById(idnum);
		
	}
	
	/*-----------------------------------------------------------------------------------------*/
	
	// to select the data from the data base we use findAll()
	public List<UserInformation> selectAllDetails() {
		 return userRepository.findAll();
	}

}
