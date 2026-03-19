package sujalshrestha.learninglogsl2c1.user.dao.interfaces;

import sujalshrestha.learninglogsl2c1.user.model.User;

import java.sql.SQLException;

public interface UserInterface {
    boolean registerUser(User user) throws SQLException;
    User loginUser(String email, String password);


}
