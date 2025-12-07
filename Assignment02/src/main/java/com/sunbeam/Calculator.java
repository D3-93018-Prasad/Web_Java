package com.sunbeam;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Calculator
 */
@WebServlet("/calculator")
public class Calculator extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		
		PrintWriter pw = response.getWriter();
			
			double num1 = Double.parseDouble(request.getParameter("num1"));
			double num2 = Double.parseDouble(request.getParameter("num2"));
			String op = request.getParameter("op");
			
			if(op == null) {
				pw.print("<h4> Error : Select Opration</h4>");
				return ;
		}
			double result = 0;
			
			switch(op) {
			case "+": result = num1 + num2;
			            break;
			            
			case "-": result = num1 - num2;
			            break;
			            
			case "*" : result = num1*num2;
			              break;
			              
			case "/" : if(num2 == 0) {
				  pw.print("<h3>Can not divide by 0 </h3>");
				  return;
			}
			else {
				result = num1/num2;
				   break;
			}
			
			}
			Operation o = new Operation(num1, num2, op, result);
			request.setAttribute("cal_Detail",o);
			//pw.print("<h2> Result :"+result+"</h2>");
			RequestDispatcher rd = request.getRequestDispatcher("result");
			rd.forward(request, response);
			System.out.println("control coming back...");
			
	}

}
