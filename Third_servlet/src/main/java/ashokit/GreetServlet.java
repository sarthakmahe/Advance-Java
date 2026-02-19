package ashokit;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class GreetServlet extends HttpServlet{
	
	public void doGet(HttpServletRequest req,HttpServletResponse resp)throws IOException{
		PrintWriter pw=resp.getWriter();
		pw.append("<h1>Hii using web.xml servlet</h1>");
		pw.append("<h1>Good evening</h1>");
	}
	
	
	

}
