package minilogin;

import java.sql.*;

public class UserDAO {

    public static class AuthResult {
        public final boolean ok;
        public final boolean firstLogin;
        public final String username;

        public AuthResult(boolean ok, boolean firstLogin, String username) {
            this.ok = ok;
            this.firstLogin = firstLogin;
            this.username = username;
        }
    }

    public AuthResult authenticate(String username, String password) throws SQLException {

        // ✅ أسماءك أنت: user, userpss, userFL
        String sql = "SELECT [user], userpss, userFL FROM users WHERE Trim([user]) = Trim(?)";

        try (Connection con = AccessDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return new AuthResult(false, false, null);

                String dbPass = rs.getString("userpss");
                if (dbPass == null || !dbPass.equals(password)) {
                    return new AuthResult(false, false, null);
                }

                boolean first = false;
                Object v = rs.getObject("userFL");
                if (v instanceof Boolean) first = (Boolean) v;
                else if (v instanceof Number) first = ((Number) v).intValue() != 0;
                else if (v != null) first = v.toString().equalsIgnoreCase("true") || v.toString().equals("1");

                // ✅ العمود الصحيح هو user
                return new AuthResult(true, first, rs.getString("user"));
            }
        }
    }

    public void updatePassword(String username, String newPassword) throws SQLException {

        String sql = "UPDATE users SET userpss = ?, userFL = ? WHERE Trim([user]) = Trim(?)";

        try (Connection con = AccessDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setBoolean(2, false);
            ps.setString(3, username);

            int n = ps.executeUpdate();
            if (n == 0) throw new SQLException("User not found.");
        }
    }
}
