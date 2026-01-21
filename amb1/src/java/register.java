import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;
public class register extends HttpServlet { 

    

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException { 

        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 

        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<title>Register - Ambulance Management System</title>"); 

        // Updated CSS for bigger, semi-transparent form
        out.println("<style>"); 
        out.println("body { font-family: Arial, sans-serif; margin:0; padding:0; height:100vh; display:flex; justify-content:center; align-items:center; position:relative; overflow:hidden; }");
        out.println("body::before { content:''; position:absolute; top:0; left:0; right:0; bottom:0; background:url('https://static.vecteezy.com/system/resources/thumbnails/056/635/853/small/ambulance-at-night-photo.jpeg') no-repeat center center fixed; background-size:cover; filter:blur(8px); z-index:-1; }");
        out.println(".form-container {");
        out.println("    background-color: rgba(255,255,255,0.9);"); // semi-transparent
        out.println("    padding: 40px;"); // bigger padding
        out.println("    border-radius: 12px;"); 
        out.println("    width: 100%; max-width: 400px;"); // bigger width
        out.println("    box-shadow: 0 6px 12px rgba(0,0,0,0.3);"); 
        out.println("    animation: slideIn 0.8s ease-out;");
        out.println("}");
        out.println("@keyframes slideIn { from { transform: translateY(-30px); opacity:0; } to { transform: translateY(0); opacity:1; } }");
        out.println("h2 { text-align:center; margin-bottom:20px; font-family:'Times New Roman'; font-size:22px; color:#333; }"); 
        out.println("input[type='text'], input[type='email'], input[type='password'], input[type='tel'] { padding:10px; margin:8px 0; width:100%; font-size:16px; border:1px solid #ccc; border-radius:5px; }");
        out.println("button { padding:10px; width:100%; margin-top:10px; background-color:#28a745; border:none; color:#fff; border-radius:5px; cursor:pointer; font-size:16px; }");
        out.println("button:hover { background-color:blue; }");
        out.println(".error { color:red; text-align:center; margin-bottom:10px; font-size:14px; }");
        out.println("</style>"); 
        out.println("</head>"); 
        out.println("<body>"); 

        out.println("<div class='form-container'>"); 
        out.println("<h2>Register - Ambulance Management System</h2>"); 

        // Display error message if registration failed 
        String errorMessage = (String) request.getAttribute("errorMessage"); 
        if (errorMessage != null) { 
            out.println("<p class='error'>" + errorMessage + "</p>"); 
        } 

        // Registration form
        out.println("<form action='register' method='POST'>"); 
        out.println("<label>Username:</label><input type='text' name='username' required>");
        out.println("<label>Password:</label><input type='password' name='password' required>");
        out.println("<label>Email:</label><input type='email' name='email' required>");
        out.println("<label>Contact Number:</label><input type='tel' name='contactnumber' required>");
        out.println("<button type='submit'>Register</button>"); 
        out.println("</form>"); 
        out.println("</div>"); 

        // Popup message after successful registration
        String popupMessage = request.getParameter("popupMessage"); 
        if (popupMessage != null && !popupMessage.isEmpty()) { 
            out.println("<script>"); 
            out.println("alert('" + popupMessage + "');");   
            out.println("window.location.href = 'newhtml.html';");  
            out.println("</script>"); 
        }

        out.println("</body>"); 
        out.println("</html>");
    } 

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String contactnumber = request.getParameter("contactnumber");

        try {
         

             try (Connection conn = DBConnection.getConnection();
)  {

                // Check if email already exists
                String checkSql = "SELECT COUNT(*) FROM users WHERE email=?";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                    checkStmt.setString(1, email);
                    ResultSet rs = checkStmt.executeQuery();
                    rs.next();

                    if (rs.getInt(1) > 0) {
                        request.setAttribute("errorMessage", "Email already registered");
                        request.getRequestDispatcher("register").forward(request, response);
                        return;
                    }
                }

                // Insert new user
                String insertSql =
                    "INSERT INTO users (username, password, email, contactnumber) VALUES (?, ?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                    pstmt.setString(1, username);
                    pstmt.setString(2, password);
                    pstmt.setString(3, email);
                    pstmt.setString(4, contactnumber);

                    int rows = pstmt.executeUpdate();

                    if (rows > 0) {
                        response.sendRedirect("register?popupMessage=User Registration successful!");
                    } else {
                        response.sendRedirect("register?popupMessage=Registration failed!");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("register?popupMessage=Database error!");
        }
    }
}
