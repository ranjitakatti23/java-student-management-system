package src.com.studentmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.jdbc.JdbcConnection;
import com.studentmanagement.db.DBConnection;
import com.studentmanagement.model.Fee;

/**
 * DAO for the `fee` table. Same pattern as StudentDAO:
 * every method opens a connection, runs one PreparedStatement, and closes up.
 *
 * Note: a student can pay fees more than once (e.g. first installment, second
 * installment), so each "Add Fee Payment" creates a NEW row in the fee table.
 * That is why "search fee" can return more than one record for the same student.
 */
public class FeeDAO {

    // ---------- CREATE ----------
    public boolean addFee(Fee fee) {
        String sql = "INSERT INTO fee (student_id, total_fee, paid_fee, pending_fee) VALUES (?, ?, ?, ?)";

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, fee.getStudentId());
            pst.setDouble(2, fee.getTotalFee());
            pst.setDouble(3, fee.getPaidFee());
            pst.setDouble(4, fee.getPendingFee());

            int rowsInserted = pst.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("ERROR while adding fee payment: " + e.getMessage());
            return false;
        }
    }

    // ---------- READ (all fee records) ----------
    public List<Fee> getAllFees() {
        List<Fee> fees = new ArrayList<>();
        String sql = "SELECT * FROM fee ORDER BY fee_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                fees.add(mapRowToFee(rs));
            }

        } catch (SQLException e) {
            System.out.println("ERROR while fetching fee details: " + e.getMessage());
        }
        return fees;
    }

    // ---------- READ (fee records for one student) ----------
    public List<Fee> getFeesByStudentId(int studentId) {
        List<Fee> fees = new ArrayList<>();
        String sql = "SELECT * FROM fee WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, studentId);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    fees.add(mapRowToFee(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR while searching fee details: " + e.getMessage());
        }
        return fees;
    }

    // ---------- Helper: converts one ResultSet row into a Fee object ----------
    private Fee mapRowToFee(ResultSet rs) throws SQLException {
        Fee fee = new Fee();
        fee.setFeeId(rs.getInt("fee_id"));
        fee.setStudentId(rs.getInt("student_id"));
        fee.setTotalFee(rs.getDouble("total_fee"));
        fee.setPaidFee(rs.getDouble("paid_fee"));
        fee.setPendingFee(rs.getDouble("pending_fee"));
        return fee;
    }
}
