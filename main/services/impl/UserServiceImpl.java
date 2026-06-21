package main.services.impl;

import main.constant.MessageConstant;
import main.dao.UserDAO;
import main.exception.AppException;
import main.model.User.User;
import main.services.IUserService;
import java.util.List;
import main.util.SecurityUtil;

public class UserServiceImpl implements IUserService {

    private final UserDAO userDAO;

    public UserServiceImpl() {
        this.userDAO = new UserDAO();
    }

    @Override
    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);

        String hashedPassword = SecurityUtil.hashSHA256(password);

        if (user == null || !user.getPassword().equals(hashedPassword)) {
            throw new AppException(MessageConstant.ERR_LOGIN_FAILED);
        }

        return user;
    }

    @Override
    public void register(User user) {
        user.setPassword(SecurityUtil.hashSHA256(user.getPassword()));
        userDAO.save(user);
    }

    @Override
    public void updateProfile(User user) {
        userDAO.update(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.getAll();
    }
    @Override
    public void changePassword(String username, String currentPassword, String newPassword) throws Exception {
        User user = userDAO.findByUsername(username);
        if (user == null) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        String hashedCurrentPassword = SecurityUtil.hashSHA256(currentPassword);
        if (!user.getPassword().equals(hashedCurrentPassword)) {
            throw new AppException("Mật khẩu hiện tại không chính xác!");
        }

        if (newPassword == null || newPassword.length() < 6) {
            throw new AppException(MessageConstant.ERR_PASSWORD_WEAK);
        }

        user.setPassword(SecurityUtil.hashSHA256(newPassword));
        userDAO.update(user);
    }
}