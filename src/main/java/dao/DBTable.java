package dao;

import connector.SqlConnector;

public class DBTable implements IDBTable {

    public void deleteUserByNameDB(String name) {
        try {
            new SqlConnector().execute("DELETE FROM users WHERE username = '" + name + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteWishlistByNameDB(String wishlistName) {
        try {
            new SqlConnector().execute("DELETE FROM wishlists WHERE title = '" + wishlistName + "';");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
