import java.sql.*;

public class PatientDAO {

    // 1. INSERT PATIENT
    public void registerPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient registered successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. DISPLAY ALL PATIENTS
    public void displayPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- PATIENT DETAILS -----");

            while (rs.next()) {

                System.out.println("Patient ID: " +
                    rs.getInt("patientId"));

                System.out.println("Patient Name: " +
                    rs.getString("patientName"));

                System.out.println("Age: " +
                    rs.getInt("age"));

                System.out.println("Disease: " +
                    rs.getString("disease"));

                System.out.println("Doctor Name: " +
                    rs.getString("doctorName"));

                System.out.println("Consultation Fee: " +
                    rs.getDouble("consultationFee"));

                System.out.println("-------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. SEARCH PATIENT USING ID
    public void searchPatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nPatient Found!");

                System.out.println("Patient ID: " +
                    rs.getInt("patientId"));

                System.out.println("Patient Name: " +
                    rs.getString("patientName"));

                System.out.println("Age: " +
                    rs.getInt("age"));

                System.out.println("Disease: " +
                    rs.getString("disease"));

                System.out.println("Doctor Name: " +
                    rs.getString("doctorName"));

                System.out.println("Consultation Fee: " +
                    rs.getDouble("consultationFee"));

            } else {

                System.out.println("Patient not found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. UPDATE DOCTOR ASSIGNMENT
    public void updateDoctor(int patientId, String newDoctorName) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE patients SET doctorName = ? WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, newDoctorName);
            ps.setInt(2, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor assigned successfully!");
            } else {
                System.out.println("Patient not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. DELETE PATIENT
    public void deletePatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "DELETE FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}