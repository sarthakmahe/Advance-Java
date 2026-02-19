package ashokit;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req , HttpServletResponse resp) throws  IOException
	{ 
		PrintWriter pw=resp.getWriter();
		
    	// String s=null;  .....................NULL POINTER EXCEPTION.......................
	    // s.length();
	
		pw.append("<h1>welcome to web application</h1>");
	}
}



