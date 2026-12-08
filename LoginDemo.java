import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginDemo extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("n1");
        String s2 = request.getParameter("n2");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root");

            Statement st = con.createStatement();
String q = "select * from regis where UNAME = '"+s1+"' AND UPASS = '"+s2+"'";
            ResultSet rs = st.executeQuery(q);
            if(rs.next())
            {
               HttpSession session  = request.getSession();
               session.setAttribute("un",s1);
                       response.sendRedirect("MenuDemo1");
            }
            else
            {
                
   out.println("invalid username and password");
}
               
            
            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}