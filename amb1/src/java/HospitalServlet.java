import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.amb1.util.DBConnection;
public class HospitalServlet extends HttpServlet {


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Add Hospital - Ambulance Management System</title>");
        out.println("<style>");
        out.println("body { font-family: 'Times New Roman'; margin:0; padding:0; display:flex; justify-content:center; align-items:center; height:100vh; background: url('https://cdn.europosters.eu/image/750/posters/ambulances-i190982.jpg') no-repeat center center fixed; background-size:cover;}");
        out.println(".form-container { background-color: rgba(255,255,255,0.9); padding: 30px; border-radius: 10px; width: 100%; max-width: 400px; box-shadow: 0 4px 10px rgba(0,0,0,0.3);}");
        out.println("input[type='text'], input[type='tel'] { width:100%; padding:10px; margin:10px 0; border-radius:5px; border:1px solid #ddd; font-size:16px; }");
        out.println("button { width:100%; padding:10px; background-color:#28a745; border:none; color:#fff; font-size:16px; border-radius:5px; cursor:pointer; }");
        out.println("button:hover { background-color:blue; }");
        out.println(".error { color:red; text-align:center; margin-bottom:15px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='form-container'>");
        out.println("<h2>Add Hospital</h2>");

        String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null) {
            out.println("<p class='error'>" + errorMessage + "</p>");
        }

        out.println("<form action='HospitalServlet' method='POST'>");
        out.println("Hospital ID: <input type='text' name='hospital_id' required><br>");
        out.println("Hospital Name: <input type='text' name='name' required><br>");
        out.println("Hospital Address: <input type='text' name='address' required><br>");
        out.println("Contact Number: <input type='tel' name='contact_number' required><br>");
        out.println("<button type='submit'>Add Hospital</button>");
        out.println("</form>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hospital_id = request.getParameter("hospital_id");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String contact_number = request.getParameter("contact_number");

        try {
          
            try (Connection conn = DBConnection.getConnection();
) {

                // Check if hospital_id already exists
                String checkSql = "SELECT COUNT(*) FROM hospitals WHERE hospital_id = ?";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                    checkStmt.setString(1, hospital_id);
                    ResultSet rs = checkStmt.executeQuery();
                    rs.next();
                    int count = rs.getInt(1);

                    if (count > 0) {
                        request.setAttribute("errorMessage", "Hospital ID '" + hospital_id + "' already exists.");
                        request.getRequestDispatcher("HospitalServlet").forward(request, response);
                    } else {
                        // Insert hospital
                        String insertSql = "INSERT INTO hospitals (hospital_id, name, address, contact_number) VALUES (?, ?, ?, ?)";
                        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                            pstmt.setString(1, hospital_id);
                            pstmt.setString(2, name);
                            pstmt.setString(3, address);
                            pstmt.setString(4, contact_number);

                            int rowsAffected = pstmt.executeUpdate();
                            if (rowsAffected > 0) {
                                response.setContentType("text/html");
                                PrintWriter out = response.getWriter();
                                out.println("<html><body>");
                                out.println("<script type='text/javascript'>");
                                out.println("alert('Hospital Added Successfully!');");
                                out.println("window.location.href = 'HospitalServlet';");
                                out.println("</script>");
                                out.println("</body></html>");
                            } else {
                                response.getWriter().println("Error in adding hospital.");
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
