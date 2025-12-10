import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JButton loadBtn;
    private JButton addBtn;
    private JLabel status;
    private JProgressBar progress;

    public Main() {
        setTitle("Task Manager");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        layoutComponents();
        initActions();
    }

    private void initComponents() {
        model = new DefaultTableModel(new String[]{"ID", "Title", "Description", "Done"}, 0);
        table = new JTable(model);

        loadBtn = new JButton("Wczytaj Zadania");
        addBtn = new JButton("Dodaj Zadanie");

        status = new JLabel("Status");
        progress = new JProgressBar();
        progress.setIndeterminate(true);
        progress.setVisible(false);
    }

    private void layoutComponents() {
        JPanel top = new JPanel();
        top.add(loadBtn);
        top.add(addBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(status, BorderLayout.WEST);
        bottom.add(progress, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);
    }

    private void initActions() {
        loadBtn.addActionListener(e -> {
            status.setText("Ładowanie danych... Proszę czekać.");
            loadBtn.setEnabled(false);
            progress.setVisible(true);

            new ZZad(model, status, loadBtn, progress).execute();
        });

        addBtn.addActionListener(e -> {
            String t = JOptionPane.showInputDialog(this, "Tytuł:");
            if (t == null || t.trim().isEmpty()) return;

            String d = JOptionPane.showInputDialog(this, "Opis:");
            status.setText("Zapisywanie...");
            loadBtn.setEnabled(false);

            new dzad(t.trim(), d == null ? "" : d.trim(), status, model, loadBtn).execute();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
