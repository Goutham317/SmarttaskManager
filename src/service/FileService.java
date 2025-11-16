package service;

import model.Task;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private final String filePath;

    public FileService(String filePath) {
        this.filePath = filePath;
    }

    public List<Task> loadTasks() {
        File f = new File(filePath);
        if (!f.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                return (List<Task>) obj;
            } else {
                return new ArrayList<>();
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean saveTasks(List<Task> tasks) {
        File f = new File(filePath);
        f.getParentFile().mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
            oos.writeObject(tasks);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
