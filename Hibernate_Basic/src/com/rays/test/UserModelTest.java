package com.rays.test;

import java.text.SimpleDateFormat;

import com.rays.model.UserModel;
import com.rays.user.UserDTO;

public class UserModelTest {

	public static void main(String[] args) throws Exception {
		addTest();
		//testFindByLogin();
	//	testAuthenticate();
	}

	private static void addTest() throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserDTO dto = new UserDTO();
		UserModel model = new UserModel();
		dto.setFirstName("shriya");
		dto.setLastName("rathore");
		dto.setLoginId("shriya@gmail.com");
		dto.setPassword("shtriya@7");
		dto.setDob(sdf.parse("2009-09-07"));
		dto.setAddress("Rajgarh");
		model.add(dto);
	}
	
	private static void testAuthenticate() {
		UserDTO dto = new UserDTO();
		UserModel model = new UserModel();

		dto = model.authenticate("abhi@gmail.com", "darsh@7");

		if (dto != null) {
			System.out.print(dto.getId());
			System.out.print("\t" + dto.getFirstName());
			System.out.print("\t" + dto.getLastName());
			System.out.print("\t" + dto.getLoginId());
			System.out.print("\t" + dto.getPassword());
			System.out.print("\t" + dto.getDob());
			System.out.println("\t" + dto.getAddress());
		} else {
			System.out.println("invalid login or password");
		}

	}

	private static void testFindByLogin() {

		UserDTO dto = new UserDTO();
		UserModel model = new UserModel();

		dto = model.findByLogin("darsh@gmail.com");

		if (dto != null) {
			System.out.print(dto.getId());
			System.out.print("\t" + dto.getFirstName());
			System.out.print("\t" + dto.getLastName());
			System.out.print("\t" + dto.getLoginId());
			System.out.print("\t" + dto.getPassword());
			System.out.print("\t" + dto.getDob());
			System.out.println("\t" + dto.getAddress());
		} else {
			System.out.println("user not found");
		}

	}
}
