import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
@WebServlet(urlPatterns = {"/InsertDemo"})
public class InsertDemo extends HttpServlet {

       protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         PrintWriter out = response.getWriter(); 
        String s1 = request.getParameter("n1");
        String s2 = request.getParameter("n2");
        String s3 = request.getParameter("n3");
        String s4 = request.getParameter("n4");
        String s5 = request.getParameter("n5");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root");
             Statement st = con.createStatement();
             int x = st.executeUpdate("insert into insmarks values ('"+s1+"' ,'"+s2+"' ,'"+s3+"' ,'"+s4+"' ,'"+s5+"'  )");



if(x!=0)
{
    out.println("data insert...");
    response.sendRedirect("ShowAll");
}
else
{
    out.println("data not insert...");
}
con.close();
        }
       catch(Exception e)
       {
           out.println(e);
       }
out.close();
       }
}









       