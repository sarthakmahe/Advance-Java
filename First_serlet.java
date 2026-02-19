package ashokit;

import java.io.IOException;
import java.io.PrintWriter;

 import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/welcome")
public class First_serlet extends HttpServlet {
	
public void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
	
	PrintWriter pw= resp.getWriter();
	pw.append("<h1>welcome to servlets</h1>");
	
}

}
