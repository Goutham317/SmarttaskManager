package gui;

import javax.swing.*;
import model.Task;
import model.Priority;
import service.TaskService;
import java.awt.*;
import java.time.LocalDate;
import java.util.Optional;

public class UpdateTaskDialog extends JDialog {
    public UpdateTaskDialog(JFrame parent, TaskService taskService, TaskTableModel tableModel, int id) {
        setTitle("Update Task");
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setModal(true);

        Optional<Task> opt = taskService.findById(id);
        if (!opt.isPresent()) return;
        Task t = opt.get();

        JTextField titleField = new JTextField(t.getTitle());
        JTextField descField = new JTextField(t.getDescription());
        JComboBox<Priority> priorityBox = new JComboBox<>(Priority.values());
        priorityBox.setSelectedItem(t.getPriority());
        JTextField dateField = new JTextField(t.getDeadline().toString());

        JButton saveBtn = new JButton("Save");

        setLayout(new GridLayout(5, 2));
        add(new JLabel("Title")); add(titleField);
        add(new JLabel("Description")); add(descField);
        add(new JLabel("Priority")); add(priorityBox);
        add(new JLabel("Deadline")); add(dateField);
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            taskService.updateTask(
                id,
                titleField.getText(),
                descField.getText(),
                (Priority) priorityBox.getSelectedItem(),
                LocalDate.parse(dateField.getText())
            );
            tableModel.setTasks(taskService.getAllTasks());
            dispose();
        });

        setVisible(true);
    }
}
