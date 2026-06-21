package main.util;

import main.model.User.Role;
import main.dao.UserDAO;
import main.model.User.User;
import java.util.List;

public class DatabaseInitializer {

    public static void init() {
        UserDAO userDAO = new UserDAO();
        List<User> allUsers = userDAO.getAll();

        User existingAdmin = null;
        for (User u : allUsers) {
            if (u.getUsername().equals("admin")) {
                existingAdmin = u;
                break;
            }
        }

        if (existingAdmin != null) {
            System.out.println("Tài khoản admin đã tồn tại. Bỏ qua khởi tạo.");
        } else {
            System.out.println("Đang khởi tạo tài khoản Admin mặc định...");

            String defaultHashedPassword = SecurityUtil.hashSHA256("123456");
            
            User admin = new User(
                1, 
                "admin", 
                defaultHashedPassword,
                "Quản trị viên hệ thống", 
                "admin@haui.edu.vn", 
                "ADMIN001", 
                Role.ADMIN,
                null
            );
            userDAO.save(admin);
            System.out.println("Khởi tạo mới hoàn tất!");
        }
    }
}