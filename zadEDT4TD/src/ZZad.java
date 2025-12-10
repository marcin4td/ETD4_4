import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZZad extends SwingWorker<List<Task>, Void> {
    private final DefaultTableModel model;
    private final JLabel status;
    private final JButton loadButton;
    private final JProgressBar progress;

    public ZZad(DefaultTableModel model, JLabel status, JButton loadButton, JProgressBar progress) {
        this.model = model;
        this.status = status;
        this.loadButton = loadButton;
        this.progress = progress;
    }

    @Override
    protected List<Task> doInBackground() throws Exception {
        Thread.sleep(4000);
        List<Task> list = new ArrayList<>();

        try (Connection conn = database.connect()) {
            if (conn == null) throw new SQLException("Brak połączenia z bazą");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM tasks");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getBoolean("is_done")
                ));
            }
        }
        return list;
    }

    @Override
    protected void done() {
        try {
            List<Task> tasks = get();
            model.setRowCount(0);
            for (Task t : tasks) {
                model.addRow(new Object[]{t.getId(), t.getTitle(), t.getDescription(), t.isDone()});
            }
            status.setText("Gotowe. Wczytano " + tasks.size() + " zadań.");
        } catch (Exception e) {
            status.setText("Błąd wczytywania.");
        }
        loadButton.setEnabled(true);
        progress.setVisible(false);
    }
}