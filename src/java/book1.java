import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;
public class book1 extends HttpServlet { 
     

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 
        String popupMessage = request.getParameter("popupMessage"); 

        out.println("<html><head><title>Update Booking</title>"); 
        out.println("<style>"); 
        out.println("body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; background-color: #f4f4f4; }"); 
        out.println("body::before { content: ''; position: absolute; top: 0; left: 0; right: 0; bottom: 0; background: url('https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSO15vNBNbv06pjTuaXYvcelK8f8CTJYWRDXZ2mvzZZmS8w5N2s4sBtiTohhtVDOPXQmIQ&usqp=CAU') no-repeat center center fixed; background-size: cover; filter: blur(8px); z-index: -1; }"); 
        out.println(".form-container { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.3); width: 400px; position: relative; z-index: 1; }"); 
        out.println("input, select, button { width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ddd; border-radius: 5px; font-family: 'Times New Roman', Times, serif; }"); 
        out.println("button { background-color: #28a745; color: white; border: none; cursor: pointer; }"); 
        out.println("button:hover { background-color: blue; }"); 
        out.println(".error { color: red; text-align: center; }"); 
        out.println("label { font-family: 'Times New Roman', Times, serif; font-size: 16px; }"); 
        out.println("h2 { font-family: 'Times New Roman', Times, serif; text-align: center; }"); 
        out.println("</style>"); 
        out.println("<script> function showPopup(message) { if (message) { alert(message); window.location.href = 'newhtml.html'; } } </script>"); 
        out.println("</head><body onload=\"showPopup('" + (popupMessage != null ? popupMessage : "") + "')\">"); 

        out.println("<div class='form-container'><h2>Update Booking</h2>"); 
        out.println("<form action='book1' method='POST'>"); 
        out.println("<label for='update_patient_id'>Patient ID (to Update): </label><input type='text' name='update_patient_id' required><br>"); 
        out.println("<label for='new_pickup_location'>New Pickup Location: </label><input type='text' name='new_pickup_location'><br>"); 
        out.println("<label for='new_destination'>New Destination: </label><input type='text' name='new_destination'><br>"); 
        out.println("<label for='new_contact_number'>New Contact Number: </label><input type='number' name='new_contact_number'><br>"); 
        out.println("<label for='new_booking_time'>New Booking Time: </label><input type='datetime-local' name='new_booking_time'><br>"); 

        // Hospital dropdown
        out.println("<label for='new_hospital_id'>Select Hospital: </label>");
        out.println("<select name='new_hospital_id' required>");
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
    out.println("<option disabled>Error loading hospitals: " + e.getMessage() + "</option>");
    e.printStackTrace();
        }
        out.println("</select><br>");

        out.println("<button type='submit' name='update' value='true'>Update Booking</button>"); 
        out.println("</form></div>"); 
        out.println("</body></html>");
    } 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        String updatePatientId = request.getParameter("update_patient_id"); 
        String newPickupLocation = request.getParameter("new_pickup_location"); 
        String newDestination = request.getParameter("new_destination"); 
        String newContactNumber = request.getParameter("new_contact_number"); 
        String newBookingTime = request.getParameter("new_booking_time"); 
        String newHospitalId = request.getParameter("new_hospital_id"); // added hospital

        try { 
          
           try (Connection conn = DBConnection.getConnection();

                 PreparedStatement pstmt = conn.prepareStatement( 
                         "UPDATE book SET pickup_location = ?, destination = ?, contact_number = ?, booking_time = ?, hospital_id = ? WHERE patient_id = ?")) { 

                pstmt.setString(1, newPickupLocation); 
                pstmt.setString(2, newDestination); 
                pstmt.setString(3, newContactNumber); 
                pstmt.setString(4, newBookingTime); 
                pstmt.setString(5, newHospitalId); 
                pstmt.setString(6, updatePatientId); 

                int rowsUpdated = pstmt.executeUpdate(); 
                if (rowsUpdated > 0) { 
                    response.sendRedirect("book1?popupMessage=Booking updated successfully!"); 
                } else { 
                    response.sendRedirect("book1?popupMessage=No record found to update."); 
                } 
            } 
        } catch (Exception e) {
    e.printStackTrace();
    response.sendRedirect("DeleteBooking?popupMessage=Database error!");
}

    } 
}
