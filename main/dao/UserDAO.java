package main.dao;

import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.User.User;
import main.util.FileContext;
import java.util.List;

public class UserDAO {
    private static final String FILE_NAME = "users.dat";

    public List<User> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public User findById(int id) {
        List<User> users = getAll();
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public User findByUsername(String username) {
        List<User> users = getAll();
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return user;
            }
        }
        return null;
    }

    public void save(User newUser) {
        List<User> users = getAll();

        if (findByUsername(newUser.getUsername()) != null) {
            throw new AppException(MessageConstant.ERR_USERNAME_EXISTS);
        }

        int maxId = 0;
        for (User u : users) {
            if (u.getId() > maxId) {
                maxId = u.getId();
            }
        }
        newUser.setId(maxId + 1);

        users.add(newUser);
        FileContext.writeToFile(FILE_NAME, users);
    }
    
    public void update(User updatedUser) {
        List<User> users = getAll();
        boolean isFound = false;

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == updatedUser.getId()) {
                User existingUsername = findByUsername(updatedUser.getUsername());
                if (existingUsername != null && existingUsername.getId() != updatedUser.getId()) {
                    throw new AppException(MessageConstant.ERR_USERNAME_EXISTS);
                }

                users.set(i, updatedUser);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, users);
    }

    public void delete(int id) {
        List<User> users = getAll();
        boolean removed = users.removeIf(user -> user.getId() == id);

        if (!removed) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, users);
    }
}
