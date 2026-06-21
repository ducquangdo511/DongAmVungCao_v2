package main.exception;

import javax.swing.JOptionPane;
import java.awt.Component;
import main.constant.MessageConstant;

public class UIExceptionHandler {
    public static void handleError(Component parent, Exception e) {
        String title = MessageConstant.TITLE_ERROR;
        String message = (e.getMessage() != null && !e.getMessage().isEmpty()) 
                         ? e.getMessage() 
                         : MessageConstant.ERR_SYSTEM;
        int messageType = JOptionPane.ERROR_MESSAGE;

        if (e instanceof AuthException) {
            title = MessageConstant.TITLE_WARNING;
            messageType = JOptionPane.WARNING_MESSAGE;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_LOGIN_FAIL;
            }
            
        } else if (e instanceof DatabaseException) {
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_DB_CONNECTION;
            }
            
        } else if (e instanceof NetworkException) {
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_DB_CONNECTION;
            }
            
        } else if (e instanceof AppException) {
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_SYSTEM;
            }
        }

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                parent, 
                message, 
                title, 
                messageType
        );
    }
}