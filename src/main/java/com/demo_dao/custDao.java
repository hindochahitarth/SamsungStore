package com.demo_dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo_entity.cust;

public class custDao {

	private SessionFactory seesionFactory;

	public custDao(SessionFactory seesionFactory) {
		super();
		this.seesionFactory = seesionFactory;
	}
	
	public boolean savecust(cust c) {
		boolean f=false;
		
		Session session = seesionFactory.openSession();		
		
		Transaction tx = session.beginTransaction();
		
		int i = (Integer)session.save(c);
		
		if(i>0) {
			f=true;
		}
		
		tx.commit();
		session.close();
		return f;
	}
}
