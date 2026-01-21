import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.amb1.util.DBConnection;
public class login extends HttpServlet {

    

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String popupMessage = request.getParameter("popupMessage");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login - Ambulance Management System</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin:0; padding:0; height:100vh; display:flex; justify-content:center; align-items:center; position:relative; overflow:hidden; }");
        out.println("body::before { content:''; position:absolute; top:0; left:0; right:0; bottom:0; background:url('https://static.vecteezy.com/system/resources/thumbnails/056/635/853/small/ambulance-at-night-photo.jpeg') no-repeat center center fixed; background-size:cover; filter:blur(8px); z-index:-1; }");

        // Updated form container CSS (bigger & semi-transparent)
        out.println(".form-container {");
        out.println("    background-color: rgba(255,255,255,0.9);"); // semi-transparent
        out.println("    padding: 40px;"); // bigger padding
        out.println("    border-radius: 12px;"); // rounded corners
        out.println("    width: 100%;");
        out.println("    max-width: 400px;"); // bigger width
        out.println("    box-shadow: 0 6px 12px rgba(0,0,0,0.3);"); // stronger shadow
        out.println("    animation: slideIn 0.8s ease-out;");
        out.println("}");
        out.println("@keyframes slideIn { from { transform: translateY(-30px); opacity:0; } to { transform: translateY(0); opacity:1; } }");
        out.println("h2 { text-align:center; margin-bottom:15px; font-family:'Times New Roman'; font-size:22px; color:#333; }"); // slightly bigger heading
        out.println("input[type='text'], input[type='password'] { padding:10px; margin:8px 0; width:100%; border:1px solid #ccc; border-radius:5px; font-size:16px; }"); // bigger input
        out.println("button { padding:10px; width:100%; margin-top:10px; background-color:#28a745; border:none; color:#fff; border-radius:5px; cursor:pointer; font-size:16px; }");
        out.println("button:hover { background-color:blue; }");
        out.println(".error { color:red; text-align:center; margin-bottom:10px; font-size:14px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='form-container'>");
        out.println("<h2>Login - Ambulance Management System</h2>");

        // Show error if login failed
        String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null) {
            out.println("<p class='error'>" + errorMessage + "</p>");
        }

        out.println("<form action='login' method='POST'>");
        out.println("<label>Username:</label><input type='text' name='username' required>");
        out.println("<label>Password:</label><input type='password' name='password' required>");
        out.println("<button type='submit'>Login</button>");
        out.println("</form>");
        out.println("</div>");

        if (popupMessage != null && !popupMessage.isEmpty()) {
            out.println("<script>alert('" + popupMessage + "');</script>");
        }

        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
          
            try (Connection conn = DBConnection.getConnection();
) {

                String sql = "SELECT * FROM users WHERE username=? AND password=?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    pstmt.setString(2, password);

                    ResultSet rs = pstmt.executeQuery();

                    if (rs.next()) {
                        // Login success → redirect to dashboard or home page
                        response.sendRedirect("newhtml.html"); // create a welcome page for logged in user
                    } else {
                        // Login failed → show error
                        request.setAttribute("errorMessage", "Invalid username or password.");
                        request.getRequestDispatcher("login").forward(request, response);
                    }
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login?popupMessage=Database error!");
        }
    }
}
