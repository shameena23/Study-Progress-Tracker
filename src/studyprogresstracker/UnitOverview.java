package studyprogresstracker;

import models.*;
import utils.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class UnitOverview extends JFrame {
    private Subject subject;

    public UnitOverview(Subject subject) {
        this.subject = subject;
        initComponents();
    }

    private void initComponents() {
        setTitle("Unit: " + subject.getName());
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel header = new JLabel("Unit");
        header.setFont(new Font("Segoe UI", Font.BOLD, 30));
        header.setForeground(new Color(144, 238, 255));

        JButton add = new JButton("+");
        add.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add.setFocusable(false);
        add.addActionListener(e -> {
            String n = JOptionPane.showInputDialog(this, "Unit Name:");
            if (n != null && !n.isBlank()) {
                subject.addUnit(new Unit(n.trim()));
                // Save all subjects, but do not reload with MainWindowLoader here!
                List<Subject> allSubjects = FileHandler.loadSubjects();
                boolean found = false;
                for (Subject s : allSubjects) {
                    if (s.getName().equals(subject.getName())) {
                        s.getUnits().clear();
                        s.getUnits().addAll(subject.getUnits());
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    allSubjects.add(subject);
                }
                FileHandler.saveSubjects(allSubjects);
                // Now reload the correct (fresh) Subject instance from file
                List<Subject> loaded = FileHandler.loadSubjects();
                for (Subject s : loaded) {
                    if (s.getName().equals(subject.getName())) {
                        dispose();
                        new UnitOverview(s).setVisible(true);
                        return;
                    }
                }
            }
        });


        JPanel headPanel = new JPanel(new BorderLayout());
        headPanel.setBackground(new Color(60,60,60));
        headPanel.add(header, BorderLayout.WEST);
        headPanel.add(add, BorderLayout.EAST);

        JPanel unitPanel = new JPanel();
        unitPanel.setLayout(new BoxLayout(unitPanel, BoxLayout.Y_AXIS));
        unitPanel.setBackground(new Color(60,60,60));
        for (Unit u : subject.getUnits()) {
            JButton btn = new JButton(u.getName());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
            btn.setMaximumSize(new Dimension(320, 35));
            btn.setForeground(new Color(144, 238, 255));
            btn.setBackground(new Color(90, 90, 90));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusable(false);

            btn.addActionListener(ev -> {
                List<Subject> latestSubjects = FileHandler.loadSubjects();
                Subject matchedSubject = null;
                Unit matchedUnit = null;
                // Find the right subject
                for (Subject s : latestSubjects) {
                    if (s.getName().equals(subject.getName())) {
                        matchedSubject = s;
                        // Now find the right unit, match by BOTH name and index
                        for (int i = 0; i < s.getUnits().size(); i++) {
                            Unit cu = s.getUnits().get(i);
                            if (cu.getName().equals(u.getName())) {
                                matchedUnit = cu;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (matchedSubject != null && matchedUnit != null) {
                    dispose();
                    new ProgressTracker(matchedSubject, matchedUnit).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Unit could not be found or is empty!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            unitPanel.add(Box.createVerticalStrut(12));
            unitPanel.add(btn);
        }


        JPanel pad = new JPanel(new BorderLayout());
        pad.setBackground(new Color(60,60,60));
        pad.add(unitPanel, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(headPanel, BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(60,60,60));
    }

    // Fix for static subject list
    static class MainWindowLoader {
        static List<Subject> loadAllSubjects() {
            return FileHandler.loadSubjects();
        }
    }
}
