package dao;

import java.sql.ResultSet;

public interface IDBTable {
    void deleteUserByNameDB(String name);
    void deleteWishlistByNameDB(String wishlistName);
}
