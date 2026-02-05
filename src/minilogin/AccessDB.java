package minilogin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AccessDB {
    private AccessDB(){}

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("UCanAccess Driver NOT FOUND. Add jars to classpath.", e);
        }
        return DriverManager.getConnection(AccessConfig.getJdbcUrl());
    }
}
