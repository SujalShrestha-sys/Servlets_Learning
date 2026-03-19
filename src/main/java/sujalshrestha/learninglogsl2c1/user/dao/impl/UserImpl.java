package sujalshrestha.learninglogsl2c1.user.dao.impl;

import sujalshrestha.learninglogsl2c1.user.dao.interfaces.UserInterface;
import sujalshrestha.learninglogsl2c1.user.model.User;
import util.DBConnection;
import util.query.user.UserQuery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserImpl implements UserInterface {
    @Override
    public boolean registerUser(User user) throws SQLException {

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(UserQuery.INSERT_USER);

        ps.setString(1, user.getUserName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());

        int rowsAffected = ps.executeUpdate();
        conn.close();
        return rowsAffected > 0;
    }

    @Override
    public User loginUser(String email, String password) {
        return null;
    }
}
