package com.rays.test;

import java.text.SimpleDateFormat;

import com.rays.model.UserModel;
import com.rays.user.UserDTO;

public class TestUpdate {

	public static void main(String[] args) throws Exception {
		
		System.out.println("hello");
		
		updatetest();

		}
		
		
		private static void updatetest () throws Exception {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			UserDTO dto = new UserDTO();
			UserModel model = new UserModel();
			dto.setFirstName("shriya");
			dto.setLastName("rathore");
			dto.setLoginId("shriyanuusxux@gmail.com");
			dto.setPassword("shtriya@7");
			dto.setDob(sdf.parse("2009-09-07"));
			dto.setAddress("Rajgarh");
			model.add(dto);
		}
		
		
	

	
	
}