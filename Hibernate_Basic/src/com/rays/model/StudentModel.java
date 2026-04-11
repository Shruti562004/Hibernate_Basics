package com.rays.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rays.user.StudentDTO;

public class StudentModel {

	public int add(StudentDTO dto) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.save(dto);
		tx.commit();
		session.close();

		return dto.getId();

	}
	
	public void update(StudentDTO dto) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx=session.beginTransaction();
		session.update(dto);
		tx.commit();
		session.close();
	}

	
	public void delete(StudentDTO dto) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx=session.beginTransaction();
		session.delete(dto);
		tx.commit();
		session.close();
	}
	
	public StudentDTO findByPk(int id) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		StudentDTO  dto = (StudentDTO) session.get(StudentDTO.class, id);
		session.close();
		return dto;
	}
}
