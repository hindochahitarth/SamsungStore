
package com.demo_dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.demo_conn.HibernateUtil;
import com.demo_entity.product;

public class proDao {
	
	
	public static void main(String[] args) {
		SessionFactory factory = HibernateUtil.getSessionFactory();
		
		Session session = factory.openSession();
		product p = session.get(product.class,1);
		System.out.print(p);
	}
	
	
}
