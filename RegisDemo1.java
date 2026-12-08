import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisDemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("u1");
        String s2 = request.getParameter("u2");
        String s3 = request.getParameter("u3");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root" );

            Statement st = con.createStatement();

            int x = st.executeUpdate("insert into regis values('"+s1+"','"+s2+"','"+s3+"')" );
            if(x!= 0)
            {
                out.println("data insert....");
                response.sendRedirect("logindemo.html");
            }
            else
            {
                out.println("data not insert....");
            }

            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}