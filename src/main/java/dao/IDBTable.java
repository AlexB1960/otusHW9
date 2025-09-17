package dao;

import java.sql.ResultSet;

public interface IDBTable {
    void deleteAllUsersLike(String userName);
    void deleteUserByNameDB(String name);
    ResultSet findByUserName(String userName);
    void deleteWishlistByNameDB(String wishlistName);
}
