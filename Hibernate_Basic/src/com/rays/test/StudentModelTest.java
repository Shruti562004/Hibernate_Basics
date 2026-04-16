package com.rays.test;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;

import com.rays.model.StudentModel;
import com.rays.user.StudentDTO;
import com.rays.user.UserDTO;

public class StudentModelTest {
	public static void main(String[] args) {

		//addTest();
		//updateTest();
		//deleteTest();
		//findByPkTest();
		//findByRollTest();
		searchTest();
	}

	

	private static void searchTest() {
		StudentDTO dto=new StudentDTO();
		StudentModel model=new StudentModel();
		
		dto.setAddress("p");
		List<StudentDTO> list=model.search(dto, 0, 0);
		Iterator it=list.iterator();
		while(it.hasNext()) {
	dto=(StudentDTO) it.next();
    System.out.println("ID: " + dto.getId());
    System.out.println("Name: " + dto.getName());
    System.out.println("Roll No: " + dto.getRollNo());
    System.out.println("Address: " + dto.getAddress());
    System.out.println("Phy: " + dto.getPhy());
			
		}
		
	}



	private static void addTest() {
		StudentDTO dto = new StudentDTO();
		StudentModel model = new StudentModel();
		dto.setRollNo(102);
		dto.setName("chinu");
		dto.setAddress("mumbai");
		dto.setPhy(78);
		dto.setChem(67);
		dto.setMaths(56);
		model.add(dto);

	}
	private static void updateTest() {
		StudentDTO dto= new StudentDTO();
		StudentModel model=new StudentModel();
		dto.setId(2);
		dto.setRollNo(202);
		dto.setName("yash");
		dto.setAddress("pune");
		dto.setPhy(44);
		dto.setChem(23);
		dto.setMaths(43);
		model.update(dto);
	}
	
	
	private static void deleteTest() {
		StudentDTO dto=new StudentDTO();
		StudentModel model=new StudentModel();
		dto.setId(3);
		model.delete(dto);
	}
	
	
	private static void findByPkTest() {
	
		StudentModel model=new StudentModel();
          StudentDTO dto=model.findByPk(2);

          if (dto != null) {
              System.out.println("ID: " + dto.getId());
              System.out.println("Name: " + dto.getName());
              System.out.println("Roll No: " + dto.getRollNo());
              System.out.println("Address: " + dto.getAddress());
          } else {
              System.out.println("Record not found");
          }
	}
	
	
	private static void findByRollTest(){
		StudentModel model=new StudentModel();
		StudentDTO dto=new StudentDTO();
		dto=model.findByRoll(202);
		if(dto!=null) {
			 System.out.println("ID: " + dto.getId());
             System.out.println("Name: " + dto.getName());
             System.out.println("Roll No: " + dto.getRollNo());
             System.out.println("Address: " + dto.getAddress());
         } else {
             System.out.println("Record not found");
         }
		
	}

}
