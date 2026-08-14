package WebApp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginSevlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try {
			try {
				ServletContext context=config.getServletContext();
				String s1=context.getInitParameter("driver");
				String s2=context.getInitParameter("url");
				String s3=context.getInitParameter("username");
				String s4=context.getInitParameter("password");
				Class.forName(s1);
				con=DriverManager.getConnection(s2,s3,s4);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			String n=request.getParameter("uname");
			String p=request.getParameter("pword");
			
			PreparedStatement pstmt=con.prepareStatement("select pword from userinfo where uname=?");
			pstmt.setString(1, n);
			ResultSet rs=pstmt.executeQuery();
			PrintWriter pw=response.getWriter();
			if (rs.next()) {

	            String dbPassword = rs.getString("pword");

	            if (dbPassword.equals(p)) {
	            	
	            	RequestDispatcher rd=request.getRequestDispatcher("welcome");
	            	rd.forward(request, response);
	                
	            } else {

	            	RequestDispatcher rd=request.getRequestDispatcher("login.html");
	            	rd.include(request, response);
	                pw.println(
	                    "<html><body bgcolor='red' text='black'>"
	                );

	                pw.println("<center>");
	                pw.println("<h1>Password Does not Match</h1>");
	                pw.println("</center>");

	                pw.println("</body></html>");
	            }

	        } else {

	        	RequestDispatcher rd=request.getRequestDispatcher("login.html");
	        	rd.include(request, response);
	            pw.println(
	                "<html><body text=red>"
	            );

	            pw.println("<center>");
	            pw.println("<h1>User does not exist</h1>");
	            pw.println("</center>");

	            pw.println("</body></html>");
	        }

		} catch (SQLException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
