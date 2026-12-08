import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class LogoutDemo extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        HttpSession session = request.getSession();
        session.invalidate();
        response.sendRedirect("Logindemo.html");
    }
}

