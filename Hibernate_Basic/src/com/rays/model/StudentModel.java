package com.rays.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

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
	
	public StudentDTO findByRoll(int roll) {
		StudentDTO dto=null;
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		
		Criteria criteria=session.createCriteria(StudentDTO.class); 
		criteria.add(Restrictions.eq("rollNo", roll));
		List<StudentDTO> list=criteria.list();
		
		if(list.size()==1) {
			dto=new StudentDTO();
			dto=list.get(0);
			
		}
		return dto;
	}
	
	
	public List search(StudentDTO dto , int pageNo, int pageSize) {
		List list=null;
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Criteria criteria=session.createCriteria(StudentDTO.class);
		if(dto!=null) {
			if(dto.getRollNo()>0) {
				criteria.add(Restrictions.eq("rollNo", dto.getRollNo()));
				
			}
			
			if(dto.getAddress()!=null &&  dto.getAddress().length()>0) {
				criteria.add(Restrictions.like("address", dto.getAddress() + "%"));
			}
		}
		
		if(pageSize>0) {
			pageNo=(pageNo-1)*pageSize;
			criteria.setFirstResult(pageNo);
			criteria.setMaxResults(pageSize);
		}
		
		list=criteria.list();
		
		return list;
		
	}
}
