import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 
import java.sql.*; 
import com.amb1.util.DBConnection;

public class DeleteBooking extends HttpServlet { 
      

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 
        String popupMessage = request.getParameter("popupMessage"); 

        out.println("<html><head><title>Delete Booking</title>"); 
        out.println("<style>"); 
        out.println("body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; background-color: #f4f4f4; }"); 
        out.println("body::before { content: ''; position: absolute; top: 0; left: 0; right: 0; bottom: 0; background: url('https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSO15vNBNbv06pjTuaXYvcelK8f8CTJYWRDXZ2mvzZZmS8w5N2s4sBtiTohhtVDOPXQmIQ&usqp=CAU') no-repeat center center fixed; background-size: cover; filter: blur(8px); z-index: -1; }"); 
        out.println(".form-container { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.3); width: 400px; position: relative; z-index: 1; }"); 
        out.println("input, button { width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ddd; border-radius: 5px; font-family: 'Times New Roman', Times, serif; }"); 
        out.println("button { background-color: #dc3545; color: white; border: none; cursor: pointer; }"); 
        out.println("button:hover { background-color: red; }"); 
        out.println(".error { color: red; text-align: center; }"); 
        out.println("label { font-family: 'Times New Roman', Times, serif; font-size: 16px; }"); 
        out.println("h2 { font-family: 'Times New Roman', Times, serif; text-align: center; }"); 
        out.println("</style>"); 
        out.println("<script> function showPopup(message) { if (message) { alert(message); window.location.href = 'newhtml.html'; } } </script>"); 
        out.println("</head><body onload=\"showPopup('" + (popupMessage != null ? popupMessage : "") + "')\">"); 

        out.println("<div class='form-container'><h2>Delete Booking</h2>"); 
        out.println("<form action='DeleteBooking' method='POST'>"); 
        out.println("<label for='patient_id'>Patient ID to Delete: </label><input type='text' name='patient_id' required><br>"); 
        out.println("<button type='submit'>Delete Booking</button>"); 
        out.println("</form></div>"); 
        out.println("</body></html>");
    } 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        String patientId = request.getParameter("patient_id"); 

        try { 
            

            try (Connection conn = DBConnection.getConnection();

                 PreparedStatement pstmt = conn.prepareStatement("DELETE FROM book WHERE patient_id = ?")) { 

                pstmt.setString(1, patientId); 
                int rowsDeleted = pstmt.executeUpdate(); 

                if (rowsDeleted > 0) { 
                    response.sendRedirect("DeleteBooking?popupMessage=Booking deleted successfully!"); 
                } else { 
                    response.sendRedirect("DeleteBooking?popupMessage=No record found to delete."); 
                } 
            } 
        } catch (Exception e) {
    e.printStackTrace();
    response.sendRedirect("DeleteBooking?popupMessage=Database error!");
}

    } 
}
