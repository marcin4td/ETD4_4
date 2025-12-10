import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class dzad extends SwingWorker<Boolean, Void> {

    private final String title;
    private final String description;
    private final JLabel status;
    private final DefaultTableModel model;
    private final JButton loadButton;

    public dzad(String title, String description, JLabel status,
                DefaultTableModel model, JButton loadButton) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.model = model;
        this.loadButton = loadButton;
    }

    @Override
    protected Boolean doInBackground() {
        try (Connection conn = database.connect()) {
            if (conn == null) {
                throw new SQLException("Brak połączenia z bazą danych");
            }

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO tasks(title, description, is_done) VALUES (?, ?, ?)"
            );

            ps.setString(1, title);
            ps.setString(2, description);
            ps.setInt(3, 0);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    protected void done() {
        try {
            if (get()) {
                status.setText("Dodano zadanie.");
                new ZZad(model, status, loadButton, null).execute();
            } else {
                status.setText("Nie zapisano.");
            }
        } catch (Exception e) {
            status.setText("Błąd zapisu.");
        }
    }
}
