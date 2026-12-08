import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;



public class MenuDemo1 extends HttpServlet {

    
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();
        String s = (String)session.getAttribute("un");
        if(s!=null)
        {  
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
            out.println("<li><a href = 'LogoutDemo'>LogOut</a></li>");
            out.println("<li>About</li><li>'contact'</li>");
            out.println("</ul></div>");
            out.println("welcome "+s);
      out.println("</body>");
      
      out.println("</html>");
        }
        else
        {
            response.sendRedirect("logindemo.html");
        }
    }
}

