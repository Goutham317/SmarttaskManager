package gui;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import model.Task;
import service.TaskService;
import java.awt.*;

public class MainWindow extends JFrame {
    private TaskService taskService;
    private JTable taskTable;
    private TaskTableModel tableModel;

    public MainWindow(TaskService taskService) {
        this.taskService = taskService;

        setTitle("Smart Task Manager");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tableModel = new TaskTableModel(taskService.getAllTasks());
        taskTable = new JTable(tableModel);
        taskTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(taskTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Add Task");
        JButton updateBtn = new JButton("Update Task");
        JButton deleteBtn = new JButton("Delete");
        JButton completeBtn = new JButton("Mark Completed");
        JButton refreshBtn = new JButton("Refresh");

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(completeBtn);
        btnPanel.add(refreshBtn);
        add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> new AddTaskDialog(this, taskService, tableModel));
        updateBtn.addActionListener(e -> updateSelected());
        deleteBtn.addActionListener(e -> deleteSelected());
        completeBtn.addActionListener(e -> markCompleted());
        refreshBtn.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    private int getSelectedId() {
        int row = taskTable.getSelectedRow();
        if (row == -1) return -1;
        return (int) tableModel.getValueAt(row, 0);
    }

    private void updateSelected() {
        int id = getSelectedId();
        if (id == -1) return;
        new UpdateTaskDialog(this, taskService, tableModel, id);
    }

    private void deleteSelected() {
        int id = getSelectedId();
        if (id == -1) return;
        taskService.deleteTask(id);
        refreshTable();
    }

    private void markCompleted() {
        int id = getSelectedId();
        if (id == -1) return;
        taskService.markCompleted(id);
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setTasks(taskService.getAllTasks());
    }
}
