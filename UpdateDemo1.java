import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;


public class UpdateDemo1 extends HttpServlet {

    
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
            out.println("<li><a href = 'ShowAll'>ShowAll</a></li>");
            out.println("<li><a href = 'updatedemo.html'>Update</a></li>");
            out.println("<li><a href = 'deletedemo.html'>Delete</a></li>");
            out.println("<li><a href = 'logindemo.html'>Login</a></li>");
            out.println("<li>About</li><li>'contact'</li>");
            out.println("<ul></div><div id = 'mydata'>");
            
            String s1 = request.getParameter("n1");
            
            try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql:///ajava67", "root","root");
             Statement st = con.createStatement();
             String q = "select * from insmarks where URNO = '"+s1+"'";
             ResultSet rs = st.executeQuery(q);
             out.println("<center>");
            
            
            if(rs.next())
            {
                 out.println("<form action = 'UpdateDemo2'>");
                out.println("<table cellpadding = '20'>");
                out.println("<tr>");
                out.println("<td>URNO.</td>");
                  out.println("<td><input type ='text' value = '"+rs.getString(1)+"' name ='n1'/></td>0; ");
                out.println("</tr>");
                
                  out.println("<tr>");
                out.println("<td>name</td>");
                out.println("<td><input type ='text' value = '"+rs.getString(2)+"' name ='n2'/></td>0; ");
                out.println("</tr>");
                
                  out.println("<tr>");
                out.println("<td>PHY</td>");
                 out.println("<td><input type ='text' value = '"+rs.getString(3)+"' name ='n3'/></td>0; ");
                out.println("</tr>");
                
                  out.println("<tr>");
                out.println("<td>CHE</td>");
                 out.println("<td><input type ='text' value = '"+rs.getString(4)+"' name ='n4'/></td>0; ");
                out.println("</tr>");
                
                  out.println("<tr>");
                out.println("<td>MATHS</td>");
                  out.println("<td><input type ='text' value = '"+rs.getString(5)+"' name ='n5'/></td>0; ");

                out.println("</tr>");
                out.println("<tr>");
                out.print("<th colspan='2'><input type = 'submit' value = 'Update' class = 'B'></th>");
out.println("</tr>");
            
             out.println("</table>");
           out.println("</form>");
            }
            
            else
            {
                    out.println("invalid rno.");
            }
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
 