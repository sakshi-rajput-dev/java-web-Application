import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class DeleteDemo extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("n1");
        
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root" );

            Statement st = con.createStatement();
            String q = "delete from insmarks where  URNO = '"+s1+"'";

            int x = st.executeUpdate(q);
            if(x>0)
            {
                
                response.sendRedirect("ShowAll");
            }
            else
            {
                out.println("Invalid ERNO....");
            }

            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}
