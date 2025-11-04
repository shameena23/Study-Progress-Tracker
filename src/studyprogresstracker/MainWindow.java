package studyprogresstracker;

import models.*;
import utils.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private List<Subject> subjects;

    public MainWindow() {
        subjects = FileHandler.loadSubjects();
        initComponents();
    }

    private void initComponents() {
        setTitle("Subjects");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel header = new JLabel("Subject");
        header.setFont(new Font("Segoe UI", Font.BOLD, 30));
        header.setForeground(new Color(144, 238, 255));
        header.setHorizontalAlignment(JLabel.LEFT);

        JButton add = new JButton("+");
        add.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add.setFocusable(false);
        add.addActionListener(e -> {
            String n = JOptionPane.showInputDialog(this, "Subject Name:");
            if (n != null && !n.isBlank()) {
                subjects.add(new Subject(n.trim()));
                FileHandler.saveSubjects(subjects);
                dispose(); new MainWindow().setVisible(true);
            }
        });

        JPanel headPanel = new JPanel(new BorderLayout());
        headPanel.setBackground(new Color(60,60,60));
        headPanel.add(header, BorderLayout.WEST);
        headPanel.add(add, BorderLayout.EAST);

        JPanel subsPanel = new JPanel();
        subsPanel.setLayout(new BoxLayout(subsPanel, BoxLayout.Y_AXIS));
        subsPanel.setBackground(new Color(60,60,60));

        for (Subject s : subjects) {
            JButton btn = new JButton(s.getName());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
            btn.setBackground(new Color(80,80,80));
            btn.setForeground(new Color(144, 238, 255));
            btn.setMaximumSize(new Dimension(320, 40));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusable(false);
            btn.addActionListener(ev -> { dispose(); new UnitOverview(s).setVisible(true); });
            subsPanel.add(Box.createVerticalStrut(14));
            subsPanel.add(btn);
        }

        JPanel pad = new JPanel(new BorderLayout());
        pad.setBackground(new Color(60,60,60));
        pad.add(subsPanel, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(headPanel, BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(60,60,60));
    }
}
