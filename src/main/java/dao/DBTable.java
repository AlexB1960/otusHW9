package dao;

import connector.SqlConnector;
import java.sql.ResultSet;

public class DBTable implements IDBTable {

    public void deleteAllUsersLike(String userName) {
        try {
            new SqlConnector().execute("DELETE FROM users WHERE username LIKE '" + userName + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteUserByNameDB(String name) {
        try {
            new SqlConnector().execute("DELETE FROM users WHERE username = '" + name + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet findByUserName(String userName) {
        ResultSet rs = null;
        try {
            rs = new SqlConnector().executeQuery("SELECT * FROM users WHERE username='" + userName + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return rs;
    }

    public void deleteWishlistByNameDB(String wishlistName) {
        try {
            new SqlConnector().execute("DELETE FROM wishlists WHERE title = '" + wishlistName + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
