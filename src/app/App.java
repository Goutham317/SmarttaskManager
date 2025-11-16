package app;

import model.Priority;
import model.Task;
import service.FileService;
import service.TaskService;
import util.Validator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class App {
    private static final String DATA_FILE = "data/tasks.ser";
    private final TaskService taskService;

    public App() {
        FileService fs = new FileService(DATA_FILE);
        taskService = new TaskService(fs);
    }

    private void showMenu() {
        System.out.println("\n==== Smart Task Manager ====");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Mark Task as Completed");
        System.out.println("6. Sort by Priority");
        System.out.println("7. Sort by Deadline");
        System.out.println("8. Exit");
    }

    private Priority readPriority() {
        while (true) {
            System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
            String p = System.console() != null ? System.console().readLine().trim() : new java.util.Scanner(System.in).nextLine().trim();
            try {
                return Priority.valueOf(p.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority.");
            }
        }
    }

    private void addTask() {
        String title = Validator.stringInput("Title: ");
        String desc = Validator.stringInput("Description: ");
        Priority pr = readPriority();
        LocalDate dl = Validator.dateInput("Deadline");
        Task t = taskService.addTask(title, desc, pr, dl);
        System.out.println("Added: " + t);
    }

    private void viewTasks(List<Task> list) {
        if (list.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task t : list) {
            System.out.println(t);
            System.out.println("-------------------------------");
        }
    }

    private void updateTask() {
        int id = Validator.intInput("Task ID to update: ");
        Optional<Task> opt = taskService.findById(id);
        if (!opt.isPresent()) {
            System.out.println("Task not found.");
            return;
        }
        Task t = opt.get();
        String title = Validator.optionalStringInput("New title", t.getTitle());
        String desc = Validator.optionalStringInput("New description", t.getDescription());
        System.out.print("New priority (press Enter to keep '" + t.getPriority() + "'): ");
        String prLine = System.console() != null ? System.console().readLine().trim() : new java.util.Scanner(System.in).nextLine().trim();
        Priority pr = t.getPriority();
        if (!prLine.isEmpty()) {
            try {
                pr = Priority.valueOf(prLine.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input, keeping old priority.");
            }
        }
        System.out.print("New deadline (YYYY-MM-DD) (press Enter to keep '" + t.getDeadline() + "'): ");
        String dlLine = System.console() != null ? System.console().readLine().trim() : new java.util.Scanner(System.in).nextLine().trim();
        if (!dlLine.isEmpty()) {
            try {
                LocalDate dl = LocalDate.parse(dlLine);
                t.setDeadline(dl);
            } catch (Exception e) {
                System.out.println("Invalid date, keeping old deadline.");
            }
        }
        boolean ok = taskService.updateTask(id, title, desc, pr, t.getDeadline());
        if (ok) {
            System.out.println("Updated.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private void deleteTask() {
        int id = Validator.intInput("Task ID to delete: ");
        boolean ok = taskService.deleteTask(id);
        System.out.println(ok ? "Deleted." : "Task not found.");
    }

    private void markCompleted() {
        int id = Validator.intInput("Task ID to mark completed: ");
        boolean ok = taskService.markCompleted(id);
        System.out.println(ok ? "Marked completed." : "Task not found.");
    }

    private void loop() {
        while (true) {
            showMenu();
            int choice = Validator.intInput("Choose: ");
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks(taskService.getAllTasks());
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    markCompleted();
                    break;
                case 6:
                    viewTasks(taskService.sortByPriority());
                    break;
                case 7:
                    viewTasks(taskService.sortByDeadline());
                    break;
                case 8:
                    System.out.println("Exiting. Bye.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

   public static void main(String[] args) {
    App app = new App();
    new gui.MainWindow(app.taskService);
}

}
