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
 * Servlet implementation class LoginnServlet
 */
@WebServlet("/LoginnServlet")
public class LoginnServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginnServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "YASH",
                    "Yash07");

            String sql = "SELECT * FROM USERS WHERE USERNAME=? AND PASSWORD=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) 
            {
            	
            	out.println("<html><body>");
                out.println("<h2 style='color:green;text-align:center;'>Login Successful!</h2>");
                out.println("<h3 style='text-align:center;'>Welcome "
                        + rs.getString("FULLNAME") + "</h3>");
                out.println("</body></html>");

            } 
            
            else 
            {

                out.println("<html><body>");
                out.println("<h2 style='color:red;text-align:center;'>Invalid Username or Password!</h2>");
                out.println("<center><a href='Loginn.html'>Try Again</a></center>");
                out.println("</body></html>");
            }

            rs.close();
            ps.close();
            con.close();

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
