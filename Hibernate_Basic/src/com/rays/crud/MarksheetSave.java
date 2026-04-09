package com.rays.crud;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rays.user.MarksheetDTO;


public class MarksheetSave {
	
	public static void main(String[] args) {
		//addTest();
		//testUpdate();
		//testDelete();
		testSearch();
	}
	
	
	public static void addTest() {
		MarksheetDTO dto=new MarksheetDTO();
		dto.setName("Chinu");
		dto.setPhy(36);
		dto.setChem(67);
		dto.setMaths(32);
		
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction ts= session.beginTransaction();
		session.save(dto);
		ts.commit();

		session.close();

		
	}
	
	public static void testUpdate() {
		MarksheetDTO dto=new MarksheetDTO();
		dto.setId(1);
		dto.setName("surbhi");
		dto.setPhy(89);
		dto.setChem(55);
		dto.setMaths(5);
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction ts= session.beginTransaction();
		session.update(dto);
		ts.commit();

		session.close();
	}
	
	public static void testDelete() {
		MarksheetDTO dto=new MarksheetDTO();
		dto.setId(4);
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction ts= session.beginTransaction();
		session.delete(dto);
		ts.commit();

		session.close();
	}

	
	public static void testSearch() {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();

		MarksheetDTO dto = (MarksheetDTO) session.get(MarksheetDTO.class, 1);
		System.out.println(dto.getId());
		System.out.println(dto.getName());
		System.out.println(dto.getPhy());
		System.out.println(dto.getChem());
		System.out.println(dto.getMaths());
		
	}
}
