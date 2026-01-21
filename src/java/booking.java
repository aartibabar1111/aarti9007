




import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;
public class booking extends HttpServlet { 

     

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws 
    ServletException, IOException { 
        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 

        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<title>Book Ambulance - Ambulance Management System</title>"); 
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
        out.println("    top: 0; left: 0; right: 0; bottom: 0;"); 
        out.println("    background: url('https://jamanetwork.com/imagelibrary/CollectionFeaturedImages/JamaNetwork/5621_emergency-medicine.png') no-repeat center center fixed;"); 
        out.println("    background-size: cover;"); 
        out.println("    filter: blur(8px);"); 
        out.println("    z-index: -1;"); 
        out.println("}"); 

        out.println(".form-container {"); 
        out.println("    background-color: rgba(255, 255, 255, 0.8);"); 
        out.println("    padding: 40px;"); 
        out.println("    border-radius: 10px;"); 
        out.println("    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);"); 
        out.println("    width: 100%; max-width: 400px;"); 
        out.println("    animation: slideIn 1s ease-out;"); 
        out.println("}"); 

        out.println("@keyframes slideIn {"); 
        out.println("    from { transform: translateY(-50px); opacity: 0; }"); 
        out.println("    to { transform: translateY(0); opacity: 1; }"); 
        out.println("}"); 

        out.println("h2 { margin-bottom: 20px; color: #333; text-align: center; font-family: Times New Roman; }"); 

        out.println("input[type='text'], input[type='email'], input[type='tel'], input[type='datetime-local'], select {"); 
        out.println("    padding: 10px; margin: 10px 0; width: 100%; font-size: 16px; border: 1px solid #ddd; border-radius: 5px; }"); 

        out.println("button { padding: 10px 20px; background-color: #28a745; border: none; color: #fff; font-size: 16px; cursor: pointer; border-radius: 5px; width: 100%; margin-top: 10px; }"); 
        out.println("button:hover { background-color: blue; }"); 

        out.println(".error { color: red; font-size: 14px; text-align: center; margin-bottom: 20px; }"); 
        out.println("</style>"); 
        out.println("</head>"); 
        out.println("<body>"); 

        out.println("<div class='form-container'>"); 
        out.println("<h2>Book Ambulance - Ambulance Management System</h2>"); 

        String errorMessage = (String) request.getAttribute("errorMessage"); 
        if (errorMessage != null) { 
            out.println("<p class='error'>" + errorMessage + "</p>"); 
        } 

        out.println("<form action='booking' method='POST'>"); 
        out.println("Patient Name: <input type='text' name='patient_name' required><br>"); 
        out.println("Patient ID: <input type='text' name='patient_id' required><br>"); 
        out.println("Pickup Location: <input type='text' name='pickup_location' required><br>"); 
        out.println("Destination: <input type='text' name='destination' required><br>"); 
        out.println("Contact Number: <input type='tel' name='contact_number' required><br>"); 
        out.println("Booking Time: <input type='datetime-local' name='booking_time' required><br>"); 

        // Hospital dropdown
        out.println("Select Hospital: <select name='hospital_id' required>");
        out.println("<option value=''>--Select Hospital--</option>");
        try {
            
           try (Connection conn = DBConnection.getConnection();
) {
                String sql = "SELECT hospital_id, name FROM hospitals";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String id = rs.getString("hospital_id");
                    String name = rs.getString("name");
                    out.println("<option value='" + id + "'>" + name + "</option>");
                }
            }
        } catch (Exception e) {
            out.println("<option disabled>Error loading hospitals</option>");
            e.printStackTrace();
        }
        out.println("</select><br>");

        out.println("<button type='submit'>Book Ambulance</button>"); 
        out.println("</form>"); 
        out.println("</div>"); 
        out.println("</body>"); 
        out.println("</html>"); 
    } 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws 
    ServletException, IOException { 
        String patient_name = request.getParameter("patient_name"); 
        String patient_id = request.getParameter("patient_id"); 
        String pickup_location = request.getParameter("pickup_location"); 
        String destination = request.getParameter("destination"); 
        String contact_number = request.getParameter("contact_number"); 
        String booking_time = request.getParameter("booking_time"); 
        String hospital_id = request.getParameter("hospital_id");

        try { 
           
            try (Connection conn = DBConnection.getConnection();
) { 
                String checkSql = "SELECT COUNT(*) FROM book WHERE patient_id = ?"; 
                try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) { 
                    checkStmt.setString(1, patient_id); 
                    ResultSet rs = checkStmt.executeQuery(); 
                    rs.next(); 
                    int count = rs.getInt(1); 

                    if (count > 0) { 
                        request.setAttribute("errorMessage", "Patient ID '" + patient_id + "' is already registered for booking."); 
                        request.getRequestDispatcher("book").forward(request, response); 
                    } else { 
                        String insertSql = "INSERT INTO book (patient_name, patient_id, pickup_location, destination, contact_number, booking_time, hospital_id) VALUES (?, ?, ?, ?, ?, ?, ?)"; 
                        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) { 
                            pstmt.setString(1, patient_name); 
                            pstmt.setString(2, patient_id); 
                            pstmt.setString(3, pickup_location); 
                            pstmt.setString(4, destination); 
                            pstmt.setString(5, contact_number); 
                            pstmt.setString(6, booking_time); 
                            pstmt.setString(7, hospital_id);

                            int rowsAffected = pstmt.executeUpdate(); 
                            if (rowsAffected > 0) { 
                                response.setContentType("text/html"); 
                                PrintWriter out = response.getWriter(); 
                                out.println("<html><body>"); 
                                out.println("<script type='text/javascript'>"); 
                                out.println("alert('Booking Successful!');"); 
                                out.println("window.location.href = 'newhtml.html';"); 
                                out.println("</script>"); 
                                out.println("</body></html>"); 
                            } else { 
                                response.getWriter().println("Error in booking ambulance."); 
                            } 
                        } 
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
