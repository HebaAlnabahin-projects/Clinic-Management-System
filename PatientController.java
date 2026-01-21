import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientController {
    public void addPatient(String name, String phone, String gender) {
        String sql = "INSERT INTO patients (name, phone, gender) VALUES (?, ?, ?)";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, gender);

            pstmt.executeUpdate(); // Saving to database
            System.out.println("Patient added successfully!");
        } catch (Exception e) {
            System.out.println("Error saving patient: " + e.getMessage());
        }
    }
}
