package com.demo_servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo_conn.HibernateUtil;
import com.demo_dao.custDao;
import com.demo_entity.cust;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String pass = req.getParameter("password");
		String address = req.getParameter("address");
		String city = req.getParameter("city");
		String state = req.getParameter("state");
		
		cust c = new cust(name, email, phone, pass, address, city, state);
		
		System.out.println(c);
		
		custDao dao = new custDao(HibernateUtil.getSessionFactory());
		
		boolean f = dao.savecust(c);
		
		HttpSession session= req.getSession();
		
		if(f) {
			session.setAttribute("msg", "Customer Register Successfully");
			System.out.println("Customer Register Successfully");
		}else {
			session.setAttribute("msg", "Something Wrong");
			System.out.println("Something Wrong");
		}
		
		resp.sendRedirect("index.jsp");
		
	}

}
