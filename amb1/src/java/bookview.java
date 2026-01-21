import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;
public class bookview extends HttpServlet { 
    

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException { 
        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 

        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<title>View Bookings - Ambulance Management System</title>"); 
        out.println("<style>");
        // Body & background
        out.println("body {");
        out.println("  font-family: 'Times New Roman', serif;");
        out.println("  margin:0; padding:0;");
        out.println("  background: url('https://www.usfa.fema.gov/img/photos/ambulance-1200w.jpg') no-repeat center center fixed;");
        out.println("  background-size: cover;");
        out.println("}");
        // Container to make table readable
        out.println(".container {");
        out.println("  width: 95%; margin: 20px auto; padding: 20px;");
        out.println("  background-color: rgba(255,255,255,0.9);");
        out.println("  border-radius: 10px;");
        out.println("  box-shadow: 0 4px 15px rgba(0,0,0,0.3);");
        out.println("}");
        // Table styling
        out.println("table { width: 100%; border-collapse: collapse; }"); 
        out.println("th, td { padding: 10px; text-align: left; border: 1px solid #ddd; }"); 
        out.println("th { background-color: #4CAF50; color: white; }"); 
        out.println("tr:nth-child(even) td { background-color: #f2f2f2; }"); 
        out.println("tr:hover { background-color: #ddd; }");
        out.println("h2 { text-align: center; margin-bottom: 20px; color: #2c3e50; }");
        out.println("</style>");
        out.println("</head>"); 
        out.println("<body>"); 
        out.println("<div class='container'>"); 
        out.println("<h2>View Bookings - Ambulance Management System</h2>"); 

        try { 
            
            try (Connection conn = DBConnection.getConnection();
) { 
                String query = "SELECT * FROM book"; 
                Statement stmt = conn.createStatement(); 
                ResultSet rs = stmt.executeQuery(query); 

                out.println("<table>"); 
                out.println("<tr><th>Patient Name</th><th>Patient ID</th><th>Pickup Location</th><th>Destination</th><th>Contact Number</th><th>Booking Time</th></tr>"); 

                while (rs.next()) { 
                    out.println("<tr>"); 
                    out.println("<td>" + rs.getString("patient_name") + "</td>"); 
                    out.println("<td>" + rs.getString("patient_id") + "</td>"); 
                    out.println("<td>" + rs.getString("pickup_location") + "</td>"); 
                    out.println("<td>" + rs.getString("destination") + "</td>"); 
                    out.println("<td>" + rs.getString("contact_number") + "</td>"); 
                    out.println("<td>" + rs.getString("booking_time") + "</td>"); 
                    out.println("</tr>"); 
                } 
                out.println("</table>"); 
            } 
        } catch (SQLException e) { 
            e.printStackTrace(); 
            out.println("<p>Database error: " + e.getMessage() + "</p>"); 
        } catch (ClassNotFoundException e) { 
            e.printStackTrace(); 
            out.println("<p>JDBC Driver not found: " + e.getMessage() + "</p>"); 
        } catch (Exception e) { 
            e.printStackTrace(); 
            out.println("<p>Error: " + e.getMessage() + "</p>"); 
        } 

        out.println("</div>"); 
        out.println("</body>"); 
        out.println("</html>"); 
    }
}
