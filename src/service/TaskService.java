package service;

import model.Task;
import model.Priority;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private List<Task> tasks;
    private int nextId;
    private final FileService fileService;

    public TaskService(FileService fileService) {
        this.fileService = fileService;
        this.tasks = fileService.loadTasks();
        this.nextId = computeNextId();
    }

    private int computeNextId() {
        return tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public Task addTask(String title, String description, Priority priority, LocalDate deadline) {
        Task t = new Task(nextId++, title, description, priority, deadline);
        tasks.add(t);
        fileService.saveTasks(tasks);
        return t;
    }

    public Optional<Task> findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    public boolean updateTask(int id, String title, String description, Priority priority, LocalDate deadline) {
        Optional<Task> opt = findById(id);
        if (opt.isPresent()) {
            Task t = opt.get();
            t.setTitle(title);
            t.setDescription(description);
            t.setPriority(priority);
            t.setDeadline(deadline);
            fileService.saveTasks(tasks);
            return true;
        }
        return false;
    }

    public boolean deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) {
            fileService.saveTasks(tasks);
        }
        return removed;
    }

    public boolean markCompleted(int id) {
        Optional<Task> opt = findById(id);
        if (opt.isPresent()) {
            Task t = opt.get();
            t.setCompleted(true);
            fileService.saveTasks(tasks);
            return true;
        }
        return false;
    }

    public List<Task> sortByPriority() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getPriority));
        return sorted;
    }

    public List<Task> sortByDeadline() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getDeadline));
        return sorted;
    }
}
