package com.sunbeam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class OutoutSetvlet
 */
@WebServlet("/result")
public class OutoutSetvlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		System.out.println("inside result");
		try(PrintWriter pw = response.getWriter()){
			
			Operation o1 = (Operation) request.getAttribute("cal_Detail");
			
			pw.print("<h1>Result Page</h1>");
			
			pw.print("<h2>"+o1.getNum1()+" "+o1.getOp()+" "+o1.getNum2()+" = "+o1.getResult()+"</h2>");
			
		}
		
		
				
	}

}
