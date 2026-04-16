package com.rays.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import com.rays.model.CompanyModel;
import com.rays.user.CompanyDTO;

public class CompanyModelTest {
public static void main(String[] args) throws ParseException {
	//addTest();
	//updateTest();
	//deleteTest();
	//findBYPkTest();
	//findByName();
	searchTest();
}

private static void searchTest() {
	CompanyDTO dto=new CompanyDTO();
	CompanyModel model=new CompanyModel();
	dto.setEmp("s");
	List list=model.search(dto, 0, 0);
	
	Iterator it=list.iterator();
	while(it.hasNext()) {
		
		dto=(CompanyDTO) it.next();
		 System.out.println(dto.getId());
		 System.out.println(dto.getName());
		 System.out.println(dto.getEmp());
		 System.out.println(dto.getDob());
	}
	
}

private static void findByName() {
	CompanyDTO dto=new CompanyDTO();
	CompanyModel model=new CompanyModel();
	dto=model.findByName("Tcs");
	
	if(dto!=null) {
		
	
	 System.out.println(dto.getId());
	 System.out.println(dto.getName());
	 System.out.println(dto.getEmp());
	 System.out.println(dto.getDob());
	}
	else {
		System.out.println("not found");
	}
}

private static void findBYPkTest() {

	CompanyModel model=new CompanyModel();
 CompanyDTO dto=   model.findById(2);
 System.out.println(dto.getId());
 System.out.println(dto.getName());
 System.out.println(dto.getEmp());
 System.out.println(dto.getDob());
	
}

private static void deleteTest() {
	CompanyDTO dto=new CompanyDTO();
	CompanyModel model=new CompanyModel();
	dto.setId(1);
	model.delete(dto);
	
}

private static void updateTest() throws Exception {
	SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	CompanyDTO dto=new CompanyDTO();
	CompanyModel model=new CompanyModel();
	dto.setId(2);
	dto.setName("TCS");
	dto.setEmp("Sandeep");
	dto.setDob(sdf.parse("2002-02-02"));
	model.update(dto);
	
}

private static void addTest() throws Exception {
	SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	CompanyDTO dto=new CompanyDTO();
	CompanyModel model=new CompanyModel();
	dto.setName("NCS");
	dto.setEmp("Chinu");
	dto.setDob(sdf.parse("2003-06-05"));
	model.add(dto);
}


}
