package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberController {

    public static boolean saveMember(MemberGym member) {
        try {
            Connection conn = TestConnection.getConnection();

            if (conn == null) {
                System.out.println("Connection null! Can't save.");
                return false;
            }

            String sql = "INSERT INTO member_gym (name, age, packages) VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, member.getName());
            stmt.setInt(2, member.getAge());
            stmt.setString(3, member.getPackage());

            stmt.executeUpdate();

            stmt.close();
            conn.close();

            return true;

        } catch (Exception e) {
            System.out.println("Failed to save: " + e.getMessage());
            return false;
        }
    }
}
