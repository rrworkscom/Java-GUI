package Backend;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class MemberController {

    public static boolean add(Member m) {
        String sql = "INSERT INTO members (name, address, phone_num, email, membership_type, registration_date, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getPhoneNum());
            ps.setString(4, m.getEmail());
            ps.setString(5, m.getMembershipType());
            ps.setDate(6, Date.valueOf(m.getRegistrationDate()));
            ps.setString(7, m.getStatus());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error added: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Member> getAll() {
        ArrayList<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection conn = ConnectionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phone_num"),
                    rs.getString("email"),
                    rs.getString("membership_type"),
                    rs.getString("registration_date"),
                    rs.getString("status")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error displayed: " + e.getMessage());
        }

        return list;
    }

    public static boolean update(Member m) {
        String sql = "UPDATE members SET name=?, address=?, phone_num=?, email=?, membership_type=?, "
                   + "registration_date=?, status=? WHERE id=?";

        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getPhoneNum());
            ps.setString(4, m.getEmail());
            ps.setString(5, m.getMembershipType());
            ps.setDate(6, Date.valueOf(m.getRegistrationDate()));
            ps.setString(7, m.getStatus());
            ps.setInt(8, m.getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM members WHERE id=?";

        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete: " + e.getMessage());
            return false;
        }
    }
}