import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.amb1.util.DBConnection;
public class FeedbackPage extends HttpServlet {

  
    // Display feedback form
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String msg = request.getParameter("msg"); // Check if message is passed

        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Feedback - Ambulance Management System</title>");
        out.println("<style>");
        out.println("body { margin:0; padding:0; font-family: 'Segoe UI', sans-serif;");
        out.println("background: url('https://www.usfa.fema.gov/img/photos/responding-ambulance-1200w.jpg') no-repeat center center fixed;");
        out.println("background-size: cover; display:flex; justify-content:center; align-items:center; min-height:100vh; }");
        out.println(".container { background: rgba(255,255,255,0.9); padding:40px; border-radius:15px;");
        out.println("box-shadow:0 10px 30px rgba(0,0,0,0.3); width:100%; max-width:500px; animation:slideIn 1s ease-out; }");
        out.println("h2 { text-align:center; margin-bottom:30px; color:#2c3e50; }");
        out.println("input[type='text'], input[type='email'], textarea, select { width:100%; padding:12px; margin:10px 0;");
        out.println("border:1px solid #ccc; border-radius:5px; font-size:16px; }");
        out.println("button { width:100%; padding:12px; background-color:#28a745; border:none; color:white; font-size:16px;");
        out.println("cursor:pointer; border-radius:5px; transition:0.3s; }");
        out.println("button:hover { background-color:#218838; transform: scale(1.05); }");
        out.println(".msg { text-align:center; padding:10px; background-color:#d4edda; color:#155724; border-radius:5px; margin-bottom:15px; }");
        out.println("@keyframes slideIn { from { transform:translateY(-50px); opacity:0; } to { transform:translateY(0); opacity:1; } }");
        out.println("</style></head><body>");

        out.println("<div class='container'>");
        out.println("<h2>Feedback Form</h2>");

        // Show success or error message if exists
        if(msg != null && !msg.isEmpty()) {
            out.println("<div class='msg'>" + msg + "</div>");
        }

        out.println("<form method='post' action='FeedbackPage'>");
        out.println("Name:<input type='text' name='name' placeholder='Your Name' required><br>");
        out.println("Email:<input type='email' name='email' placeholder='Your Email' required><br>");
        out.println("Feedback:<textarea name='feedback' rows='5' placeholder='Your Feedback' required></textarea><br>");
        out.println("Rating:<select name='rating' required>");
        out.println("<option value=''>Select Rating</option>");
        out.println("<option value='1'>1 - Poor</option>");
        out.println("<option value='2'>2 - Fair</option>");
        out.println("<option value='3'>3 - Good</option>");
        out.println("<option value='4'>4 - Very Good</option>");
        out.println("<option value='5'>5 - Excellent</option>");
        out.println("</select><br>");
        out.println("<button type='submit'>Submit Feedback</button>");
        out.println("</form></div>");

        out.println("</body></html>");
    }

    // Handle form submission
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String feedback = request.getParameter("feedback");
        String rating = request.getParameter("rating");

        try {
           
            try (Connection conn = DBConnection.getConnection();
) {
                String sql = "INSERT INTO feedback (name, email, feedback, rating) VALUES (?, ?, ?, ?)";
                try(PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, feedback);
                    ps.setInt(4, Integer.parseInt(rating));
                    ps.executeUpdate();
                }
            }
            // Redirect back with success message
            response.sendRedirect("FeedbackPage?msg=Thank you! Your feedback was submitted successfully.");
        } catch(Exception e) {
            e.printStackTrace();
            response.sendRedirect("FeedbackPage?msg=Error submitting feedback. Please try again.");
        }
    }
}
