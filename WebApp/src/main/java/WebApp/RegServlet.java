package WebApp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RegServlet
 */
@WebServlet("/reg")
public class RegServlet extends HttpServlet {
	Connection con;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegServlet() {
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
			this.con.close();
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
					String s1 = request.getParameter("fname");
					String s2 = request.getParameter("lname");
					String s3 = request.getParameter("uname");
					String s4 = request.getParameter("pword");
					
					PreparedStatement pstmt=this.con.prepareStatement("insert into userinfo values(?,?,?,?)");
					pstmt.setString(1, s1);
					pstmt.setString(2, s2);
					pstmt.setString(3, s3);
					pstmt.setString(4, s4);
					pstmt.executeUpdate();
					
					PrintWriter pw=response.getWriter();
					
					pw.println("<html><body bgcolor=yellow text=red><center>");
					pw.println("<h1>Registration Sucessfull</h1>");
					pw.println("<a href=login.html>LOGIN</a>");
					pw.println("</center></body></html>");
				} catch (SQLException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}

}
