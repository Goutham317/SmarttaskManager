package gui;

import javax.swing.*;
import model.Priority;
import service.TaskService;
import java.awt.*;
import java.time.LocalDate;

public class AddTaskDialog extends JDialog {
    public AddTaskDialog(JFrame parent, TaskService taskService, TaskTableModel tableModel) {
        setTitle("Add Task");
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setModal(true);

        JTextField titleField = new JTextField();
        JTextField descField = new JTextField();
        JComboBox<Priority> priorityBox = new JComboBox<>(Priority.values());
        JTextField dateField = new JTextField("2025-12-01");

        JButton saveBtn = new JButton("Save");

        setLayout(new GridLayout(5, 2));
        add(new JLabel("Title")); add(titleField);
        add(new JLabel("Description")); add(descField);
        add(new JLabel("Priority")); add(priorityBox);
        add(new JLabel("Deadline")); add(dateField);
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            taskService.addTask(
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
