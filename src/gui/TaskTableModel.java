package gui;

import javax.swing.table.AbstractTableModel;
import model.Task;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {
    private List<Task> tasks;
    private String[] columns = {"ID", "Title", "Priority", "Deadline", "Completed"};

    public TaskTableModel(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return tasks.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Task t = tasks.get(row);
        switch (col) {
            case 0: return t.getId();
            case 1: return t.getTitle();
            case 2: return t.getPriority();
            case 3: return t.getDeadline();
            case 4: return t.isCompleted();
        }
        return null;
    }

    @Override
    public String getColumnName(int col) {
        return columns[col];
    }
}
