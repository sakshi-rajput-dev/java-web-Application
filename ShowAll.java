import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;


public class ShowAll extends HttpServlet {

    
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
           
            out.println("<html>");
            out.println("<head>");
            out.println("<link rel ='stylesheet' href = 'abc.css'/>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<div id = 'mymenu'>");
            out.println("<ul>");
            out.println("<li>Home</li>");
            out.println("<li><a href = 'insertiondemo.html'>Insert</a></li>");
            out.println("<li><a href = 'searchdemo.html'>search</a></li>");
            out.println("<li><a href = 'ShowAll'>Insert</a></li>");
            out.println("<li><a href = 'updatedemo.html'>Update</a></li>");
            out.println("<li><a href = 'deletedemo.html'>Delete</a></li>");
            out.println("<li><a href = 'logindemo.html'>Login</a></li>");
            out.println("<li>About</li><li>'contact'</li>");
            out.println("</ul></div><div id = 'mydata'>");
            
            try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root");
             Statement st = con.createStatement();
             String q = "select * from insmarks";
             ResultSet rs = st.executeQuery(q);
             out.println("<center>");
            out.println("<table cellpadding = '20'>");
            
            while(rs.next())
            {
                out.println("<tr>");
                out.println("<td>"+rs.getString(1)+"</td>");
                out.println("<td>"+rs.getString(2)+"</td>");
                out.println("<td>"+rs.getString(3)+"</td>");
                out.println("<td>"+rs.getString(4)+"</td>");
                out.println("<td>"+rs.getString(5)+"</td>");
                out.println("</tr>");
            }
             out.println("</table>");
            out.println("</center>");
            con.close();
            }
            catch(Exception e)
            {
                out.println(e);
            }
                
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
 