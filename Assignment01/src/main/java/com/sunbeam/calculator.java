package com.sunbeam;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class calculator
 */
@WebServlet("/calculator")
public class calculator extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("in init "+getClass());
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("in destroy "+getClass());
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		double num1 = Double.parseDouble(request.getParameter("num1"));
		double num2 = Double.parseDouble(request.getParameter("num2"));
		
//		String op = request.getParameter("op");
		String op = request.getParameter("op");

	    if (op == null) {
	        pw.println("<h3>Error: Please select an operation.</h3>");
	        return;
	    }
		
		double result = 0;
		 
		switch(op) {
		case "add": result = num1 + num2;
		            break;
		            
		case "sub" : result = num1 - num2;
		             break;
		             
		case "mul" : result =num1 * num2;
		             break;
		   
		case "div" : if(num2 == 0) {
			
			         System.out.println("<h2>Error : cannot divide by 0 </h2>");
			         return;
		                     }
		            result = num1/num2;
		             break;
			               
		}
//		System.out.println("<h2>Result :"+result+"</h2>");
		
//		

		pw.print("<h2> Result "+result+"</h2>");
		
	}

}
