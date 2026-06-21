package main.util;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileContext {
    private static final String BASE_DIR = "src/main/resources/data/";

    static {
        File directory = new File(BASE_DIR);
        if (!directory.exists()) {
            boolean isCreated = directory.mkdirs();
            if (!isCreated) {
                System.err.println("Cảnh báo: Không thể tạo thư mục " + BASE_DIR);
            }
        }
    }

    public static <T> void writeToFile(String fileName, List<T> dataList) {
        File file = new File(BASE_DIR + fileName);
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(dataList);
        } catch (IOException e) {
            e.printStackTrace();
            throw new AppException(MessageConstant.ERR_FILE_WRITE + " (" + fileName + ")");
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> readFromFile(String fileName) {
        File file = new File(BASE_DIR + fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<T>) ois.readObject();
        } catch (EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            throw new AppException(MessageConstant.ERR_FILE_READ + " (" + fileName + ")");
        }
    }
}