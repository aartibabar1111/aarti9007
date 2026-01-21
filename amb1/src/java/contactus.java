import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;
public class contactus extends HttpServlet { 

     

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 

        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<title>Contact Us - Ambulance Management System</title>"); 
        out.println("<style>"); 

        out.println("body {"); 
        out.println("    font-family: Arial, sans-serif;"); 
        out.println("    margin: 0;"); 
        out.println("    padding: 0;"); 
        out.println("    height: 100vh;"); 
        out.println("    display: flex;"); 
        out.println("    justify-content: center;"); 
        out.println("    align-items: center;"); 
        out.println("    position: relative;"); 
        out.println("    overflow: hidden;"); 
        out.println("}"); 

        out.println("body::before {"); 
        out.println("    content: '';"); 
        out.println("    position: absolute;"); 
        out.println("    top: 0;"); 
        out.println("    left: 0;"); 
        out.println("    right: 0;"); 
        out.println("    bottom: 0;"); 
        out.println("    background: url('https://www.hospertz.com/wp-content/uploads/2021/10/new-pic-1.jpg') no-repeat center center fixed;"); 
        out.println("    background-size: cover;"); 
        out.println("    filter: blur(8px);"); 
        out.println("    z-index: -1;"); 
        out.println("}"); 

        out.println(".form-container {"); 
        out.println("    background-color: rgba(255, 255, 255, 0.8);"); 
        out.println("    padding: 40px;"); 
        out.println("    border-radius: 10px;"); 
        out.println("    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);"); 
        out.println("    width: 100%;"); 
        out.println("    max-width: 400px;"); 
        out.println("    animation: slideIn 1s ease-out;"); 
        out.println("}"); 

        out.println("@keyframes slideIn {"); 
        out.println("    from { transform: translateY(-50px); opacity: 0; }"); 
        out.println("    to { transform: translateY(0); opacity: 1; }"); 
        out.println("}"); 

        out.println("h2 { margin-bottom: 20px; color: #333; text-align: center; font-family: Times New Roman; }"); 
        out.println("input[type='text'], input[type='email'], textarea { padding: 10px; margin: 10px 0; width: 100%; font-size: 16px; border: 1px solid #ddd; border-radius: 5px; }"); 
        out.println("button { padding: 10px 20px; background-color: #28a745; border: none; color: #fff; font-size: 16px; cursor: pointer; border-radius: 5px; width: 100%; margin-top: 10px; }"); 
        out.println("button:hover { background-color: blue; }"); 
        out.println(".error { color: red; font-size: 14px; text-align: center; margin-bottom: 20px; }"); 
        out.println("</style>"); 

        out.println("</head>"); 
        out.println("<body>"); 
        out.println("<div class='form-container'>"); 
        out.println("<h2>Contact Us</h2>"); 

        String errorMessage = (String) request.getAttribute("errorMessage"); 
        if (errorMessage != null) { 
            out.println("<p class='error'>" + errorMessage + "</p>"); 
        } 

        out.println("<form action='contactus' method='POST'>"); 
        out.println("Name: <input type='text' name='name' required><br>"); 
        out.println("Email: <input type='email' name='email' required><br>"); 
        out.println("Subject: <input type='text' name='subject' required><br>"); 
        out.println("Message: <textarea name='message' required></textarea><br>"); 
        out.println("<button type='submit'>Submit</button>"); 
        out.println("</form>"); 
        out.println("</div>"); 
        out.println("</body>"); 
        out.println("</html>"); 
    } 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        String name = request.getParameter("name"); 
        String email = request.getParameter("email"); 
        String subject = request.getParameter("subject"); 
        String message = request.getParameter("message"); 

        try { 
            
            try (Connection conn = DBConnection.getConnection();
) { 
                String insertSql = "INSERT INTO contactus (name, email, subject, message) VALUES (?, ?, ?, ?)"; 
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) { 
                    pstmt.setString(1, name); 
                    pstmt.setString(2, email); 
                    pstmt.setString(3, subject); 
                    pstmt.setString(4, message); 

                    int rowsAffected = pstmt.executeUpdate(); 
                    if (rowsAffected > 0) { 
                        response.setContentType("text/html"); 
                        PrintWriter out = response.getWriter(); 
                        out.println("<html><body>"); 
                        out.println("<script type='text/javascript'>"); 
                        out.println("alert('Your message has been successfully submitted!');"); 
                        out.println("window.location.href = 'newhtml.html';"); 
                        out.println("</script>"); 
                        out.println("</body></html>"); 
                    } else { 
                        request.setAttribute("errorMessage", "Error in submitting your message. Please try again."); 
                        request.getRequestDispatcher("contactus").forward(request, response); 
                    } 
                } 
            } catch (SQLException e) { 
                e.printStackTrace(); 
                response.getWriter().println("Database error: " + e.getMessage()); 
            } 
        } catch (ClassNotFoundException e) { 
            e.printStackTrace(); 
            response.getWriter().println("JDBC Driver not found: " + e.getMessage()); 
        } catch (Exception e) { 
            e.printStackTrace(); 
            response.getWriter().println("Error: " + e.getMessage()); 
        } 
    } 
}
