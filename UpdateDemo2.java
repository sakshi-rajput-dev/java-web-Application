import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class UpdateDemo2 extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("n1");
        String s2 = request.getParameter("n2");
        String s3 = request.getParameter("n3");
        String s4 = request.getParameter("n4");
        String s5 = request.getParameter("n5");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root" );

            Statement st = con.createStatement();
            String q = "Update insmarks set UNAME = '"+s2+"',  UPHY = '"+s3+"',  UCHE = '"+s4+"',  UMATH = '"+s5+"' where  URNO = '"+s1+"'";

            int x = st.executeUpdate(q);
            if(x!= 0)
            {
                
                response.sendRedirect("ShowAll");
            }
            else
            {
                out.println("data not update....");
            }

            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}