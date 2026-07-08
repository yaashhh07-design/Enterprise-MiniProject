package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class RegisterrServlet
 */
@WebServlet("/RegisterrServlet")
public class RegisterrServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterrServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        String fullname = request.getParameter("fullname");
	        String email = request.getParameter("email");
	        String mobile = request.getParameter("mobile");
	        String username = request.getParameter("username");
	        String password = request.getParameter("password");
	        String gender = request.getParameter("gender");
	        String address = request.getParameter("address");

	        try {

	            Class.forName("oracle.jdbc.driver.OracleDriver");

	            Connection con = DriverManager.getConnection(
	                    "jdbc:oracle:thin:@localhost:1521:xe",
	                    "YASH",
	                    "Yash07");

	            String sql = "INSERT INTO USERS(USER_ID, FULLNAME, EMAIL, MOBILE, USERNAME, PASSWORD, GENDER, ADDRESS) VALUES(USER_SEQ.NEXTVAL,?,?,?,?,?,?,?)";
	            
	            String check = "SELECT * FROM USERS WHERE USERNAME=?";
	            PreparedStatement checkPs = con.prepareStatement(check);
	            checkPs.setString(1, username);

	            ResultSet rs = checkPs.executeQuery();

	            if (rs.next()) 
	            {
	                out.println("<h2 style='color:red;'>Username already exists!</h2>");

	                rs.close();
	                checkPs.close();
	                con.close();

	                return;
	            }
	            
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, fullname);
	            ps.setString(2, email);
	            ps.setString(3, mobile);
	            ps.setString(4, username);
	            ps.setString(5, password);
	            ps.setString(6, gender);
	            ps.setString(7, address);

	            int i = ps.executeUpdate();

	            if (i > 0) 
	            {

	                ps.close();
	                rs.close();
	                checkPs.close();
	                con.close();

	                response.sendRedirect("Loginn.html");
	                return;

	            } 
	            
	            else
	            {
	                out.println("<h2 style='color:red;text-align:center;'>Registration Failed!</h2>");
	            }
	            
	            rs.close();
	            checkPs.close();

	        } 
	        
	        catch (Exception e) 
	        {
	            e.printStackTrace();
	            out.println("<h3 style='color:red;'>" + e.getMessage() + "</h3>");
	        }

	         out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
