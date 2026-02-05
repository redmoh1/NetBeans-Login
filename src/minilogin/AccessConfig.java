
package minilogin;

import java.io.File;

public class AccessConfig {
    public static String getDbPath() {
        return "database" + File.separator + "login.accdb";
    }
    public static String getJdbcUrl() {
        return "jdbc:ucanaccess://" + new File(getDbPath()).getAbsolutePath();
    }
}
