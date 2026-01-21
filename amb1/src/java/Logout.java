import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import com.amb1.util.DBConnection;
public class Logout extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Background image page before logout
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Logout - Ambulance Management</title>");
        out.println("<style>");
        out.println("body {");
        out.println("  margin:0; padding:0; font-family: 'Segoe UI', sans-serif;");
        out.println("  height:100vh; display:flex; justify-content:center; align-items:center;");
        out.println("  background: url('https://images.unsplash.com/photo-1579037005241-a79202c7e9fd?fm=jpg&q=60&w=3000&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8YW1idWxhbmNlfGVufDB8fDB8fHww') no-repeat center center fixed;");
        out.println("  background-size: cover;");
        out.println("}");
        out.println(".container { background: rgba(255,255,255,0.85); padding:50px 40px; border-radius:15px; box-shadow: 0 15px 35px rgba(0,0,0,0.3); text-align:center; animation: slideIn 1s ease-out; }");
        out.println("h1 { color:#333; margin-bottom:20px; font-size:28px; }");
        out.println("p { color:#555; margin-bottom:30px; font-size:16px; }");
        out.println("button { padding:15px 40px; font-size:16px; border:none; border-radius:8px; background:#dc3545; color:white; cursor:pointer; transition:0.3s; }");
        out.println("button:hover { background:#c82333; transform: scale(1.05); }");
        out.println("@keyframes slideIn { from { transform: translateY(-50px); opacity:0; } to { transform: translateY(0); opacity:1; } }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Are you sure you want to logout?</h1>");
        out.println("<p>Click Logout below to safely exit your session.</p>");
        out.println("<form method='post' action='Logout'>");
        out.println("<button type='submit'>Logout</button>");
        out.println("</form>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Invalidate session
        HttpSession session = request.getSession(false);
        if(session != null) session.invalidate();

        // Show logout success message
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Logout Successful</title>");
        out.println("<style>");
        out.println("body { margin:0; padding:0; font-family: 'Segoe UI', sans-serif; height:100vh; display:flex; justify-content:center; align-items:center;");
        out.println("background: url('https://images.unsplash.com/photo-1579037005241-a79202c7e9fd?fm=jpg&q=60&w=3000&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8YW1idWxhbmNlfGVufDB8fDB8fHww') no-repeat center center fixed; background-size: cover; }");
        out.println(".container { background: rgba(255,255,255,0.85); padding:50px 40px; border-radius:15px; box-shadow: 0 15px 35px rgba(0,0,0,0.3); text-align:center; animation: slideIn 1s ease-out; }");
        out.println("h1 { color:#333; margin-bottom:20px; font-size:28px; }");
        out.println("p { color:#555; margin-bottom:30px; font-size:16px; }");
        out.println("button { padding:15px 40px; font-size:16px; border:none; border-radius:8px; background:#28a745; color:white; cursor:pointer; transition:0.3s; }");
        out.println("button:hover { background:#218838; transform: scale(1.05); }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Logout Successful!</h1>");
        out.println("<p>You have been safely logged out.</p>");
        out.println("<button onclick=\"window.location.href='index.html'\">Go to Login Page</button>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
