package com.flm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.flm.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	// this jpa repo will give us all the methods just like how session, and other
	// classes gave some methods for db operations

	
	@Query("Select u from User u where userName = :userName ")  //only class name and class fields need to be given as it will understand java
	User findByName(@Param("userName")String name); 
	
	
	@Query(value = "Select * from usersinfo where age = :age", nativeQuery = true)
	User findByUserAge(@Param("age") int userAge);
	
//	we can write above method below like this
//	@Query(value = "Select * from usersinfo where age = ?1", nativeQuery = true)
//	User findByUserAge(int userAge);
//   but below is not allowed
//	@Query(value = "Select * from usersinfo where age = :age", nativeQuery = true)
//	User findByUserAge(int userAge);
//---------------------------------------------------------
	
	//Find Methods
	
	User findByUserName(String name);
	
	User findByUserNameAndAge(String name, int age);
	
	User findByUserNameOrAge(String name, int age);
	
	List<User> findByUserNameStartingWith(String name);
	
		
	
}