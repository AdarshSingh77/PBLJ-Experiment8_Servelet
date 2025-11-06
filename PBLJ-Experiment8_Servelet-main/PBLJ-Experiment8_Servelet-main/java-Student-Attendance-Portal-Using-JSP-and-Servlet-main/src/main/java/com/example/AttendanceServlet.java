package com.example;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date; // Use java.sql.Date for JDBC
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

// Use 'javax' for Tomcat 9
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * This servlet saves attendance data to the database.
 */
@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {

    // Same H2 Database connection as the last project
    private static final String DB_URL = "jdbc:h2:~/employeedb";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    /**
     * init() is called once when the servlet starts.
     * We use it to create our 'Attendance' table.
     */
    @Override
    public void init() throws ServletException {
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();

            // Create the 'Attendance' table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS Attendance (" +
                                    "  AttendanceID INT AUTO_INCREMENT PRIMARY KEY, " +
                                    "  StudentID INT, " +
                                    "  AttendanceDate DATE, " +
                                    "  Status VARCHAR(50)" +
                                    ")";
            stmt.execute(createTableSQL);

            System.out.println("Attendance table created or already exists.");
            stmt.close();
            conn.close();

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException("Could not initialize database for attendance", e);
        }
    }

    /**
     * doGet() is not used, since our form uses POST.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Redirect any GET requests back to the form
        response.sendRedirect("index.jsp");
    }

    /**
    * doPost() handles the form submission.
    */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String studentId = request.getParameter("studentId");
        String dateStr = request.getParameter("attDate");
        String status = request.getParameter("status");

        Connection conn = null;
        PreparedStatement pstmt = null;
        String redirectMessage = "success"; // Assume success

        try {
            // 1. Get database connection
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // 2. Create the SQL INSERT statement
            String sql = "INSERT INTO Attendance (StudentID, AttendanceDate, Status) VALUES (?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);

            // 3. Set the parameters
            // We must convert the ID string to an int
            pstmt.setInt(1, Integer.parseInt(studentId));
            
            // We must convert the date string ("YYYY-MM-DD") to a java.sql.Date
            pstmt.setDate(2, Date.valueOf(dateStr)); 
            
            pstmt.setString(3, status);

            // 4. Execute the insert
            pstmt.executeUpdate();

        } catch (SQLException e) {
            redirectMessage = "Database_Error:_" + e.getMessage().replace(" ", "_");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            redirectMessage = "Error:_Student_ID_must_be_a_number.";
        } catch (IllegalArgumentException e) {
            redirectMessage = "Error:_Invalid_date_format.";
        } finally {
            // 5. Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // 6. Redirect back to the JSP page with a success/error message
        response.sendRedirect("index.jsp?message=" + redirectMessage);
    }
}