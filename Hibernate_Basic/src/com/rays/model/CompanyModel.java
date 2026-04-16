package com.rays.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import com.rays.user.CompanyDTO;
import com.rays.user.StudentDTO;

public class CompanyModel {
	
	public int add(CompanyDTO dto) throws Exception {
  
		CompanyDTO existdto=findByName(dto.getName());
		if(existdto!=null) {
			throw new Exception("Name already exists");
		}
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		
		Transaction ts=session.beginTransaction();
		session.save(dto);
		ts.commit();
		
		session.close();
		
		
		return dto.getId();
	}

	
	public void update(CompanyDTO dto) throws Exception {
		
		CompanyDTO existdto=findByName(dto.getName());
		if(existdto!=null && existdto.getId()!=dto.getId()) {
			throw new Exception("Name already exists");
		}
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		
		Transaction ts=session.beginTransaction();
		session.update(dto);
		ts.commit();
		session.close();
	}
	
	public void delete(CompanyDTO dto) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		
		Transaction ts=session.beginTransaction();
		session.delete(dto);
		ts.commit();
		session.close();
	}
	
	public CompanyDTO findById(int pk) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		
		CompanyDTO dto=(CompanyDTO) session.get(CompanyDTO.class, 2);
		
		session.close();
		
		return dto;
		
	}
	
	
	public CompanyDTO findByName(String name) {
		CompanyDTO dto=null;
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Criteria criteria=session.createCriteria(CompanyDTO.class);
		criteria.add(Restrictions.eq("name", name));
	
List<CompanyDTO> list=criteria.list();
		
		if(list.size()==1) {
			dto=new CompanyDTO();
			dto=list.get(0);
			
		}
		return dto;
	}
	
	
	public List search(CompanyDTO dto, int pageNo,int pageSize) {
		
		List list=null;
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Criteria criteria=session.createCriteria(CompanyDTO.class);
		
		
		if(dto!=null) {
			if(dto.getId()>0) {
				criteria.add(Restrictions.eq("id", dto.getId()));
			}
			
			if(dto.getEmp()!=null && dto.getEmp().length()>0) {
				criteria.add(Restrictions.like("emp" , dto.getEmp() +"%"));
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
