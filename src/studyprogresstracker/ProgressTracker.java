package studyprogresstracker;

import models.*;
import utils.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProgressTracker extends JFrame {
    private Subject subject;
    private Unit unit;

    public ProgressTracker(Subject subject, Unit unit) {
        this.subject = subject;
        this.unit = unit;
        initComponents();
    }

    private void initComponents() {
        // Calculate percentages
        int fhTotal = unit.getFirstHalfTopics().size();
        int lhTotal = unit.getLastHalfTopics().size();
        int fhDone = 0, lhDone = 0;
        for (Boolean b : unit.getFirstHalfCompleted()) if (b) fhDone++;
        for (Boolean b : unit.getLastHalfCompleted()) if (b) lhDone++;
        int fhPct = fhTotal == 0 ? 0 : (int)Math.round(fhDone * 100.0 / fhTotal);
        int lhPct = lhTotal == 0 ? 0 : (int)Math.round(lhDone * 100.0 / lhTotal);
        int tDone = fhDone + lhDone, tTotal = fhTotal + lhTotal;
        int totalPct = tTotal == 0 ? 0 : (int)Math.round(tDone * 100.0 / tTotal);

        DonutProgressPanel donut = new DonutProgressPanel(fhPct, lhPct, totalPct, tDone, tTotal);

        // Frame setup
        setTitle(subject.getName() + ": " + unit.getName());
        setSize(470, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(60, 60, 60));

        JLabel header = new JLabel(subject.getName() + " : " + unit.getName());
        header.setFont(new Font("Segoe UI", Font.ITALIC, 19));
        header.setForeground(new Color(144, 238, 255));
        header.setHorizontalAlignment(JLabel.CENTER);

        JPanel topicPanel = new JPanel(new GridLayout(1, 2, 18, 0));
        topicPanel.setBackground(new Color(60, 60, 60));

        // FIRST HALF --------------------------------------------------------
        DefaultListModel<String> model1 = new DefaultListModel<>();
        for (int i = 0; i < unit.getFirstHalfTopics().size(); i++) {
            String s = unit.getFirstHalfTopics().get(i) + (unit.getFirstHalfCompleted().get(i) ? " ✓" : "");
            model1.addElement(s);
        }
        JList<String> list1 = new JList<>(model1);
        list1.setBackground(new Color(90, 90, 90));
        JScrollPane pane1 = new JScrollPane(list1);

        JPanel p1 = new JPanel(new BorderLayout());
        p1.setBackground(new Color(60, 60, 60));
        JLabel lhf = new JLabel("First Half");
        lhf.setForeground(new Color(144, 238, 255));
        JButton add1 = new JButton("+");
        add1.addActionListener(e -> {
            String t = JOptionPane.showInputDialog(this, "First Half Topic:");
            if (t != null && !t.isBlank()) {
                unit.addFirstHalfTopic(t.trim());
                saveUnitData();
                refresh();
            }
        });
        p1.add(lhf, BorderLayout.NORTH);
        p1.add(pane1, BorderLayout.CENTER);
        p1.add(add1, BorderLayout.SOUTH);

        // LAST HALF --------------------------------------------------------
        DefaultListModel<String> model2 = new DefaultListModel<>();
        for (int i = 0; i < unit.getLastHalfTopics().size(); i++) {
            String s = unit.getLastHalfTopics().get(i) + (unit.getLastHalfCompleted().get(i) ? " ✓" : "");
            model2.addElement(s);
        }
        JList<String> list2 = new JList<>(model2);
        list2.setBackground(new Color(90, 90, 90));
        JScrollPane pane2 = new JScrollPane(list2);

        JPanel p2 = new JPanel(new BorderLayout());
        p2.setBackground(new Color(60, 60, 60));
        JLabel lhl = new JLabel("Last Half");
        lhl.setForeground(new Color(144, 238, 255));
        JButton add2 = new JButton("+");
        add2.addActionListener(e -> {
            String t = JOptionPane.showInputDialog(this, "Last Half Topic:");
            if (t != null && !t.isBlank()) {
                unit.addLastHalfTopic(t.trim());
                saveUnitData();
                refresh();
            }
        });
        p2.add(lhl, BorderLayout.NORTH);
        p2.add(pane2, BorderLayout.CENTER);
        p2.add(add2, BorderLayout.SOUTH);

        // MARK TOPICS COMPLETED --------------------------------------------
        list1.addListSelectionListener(e -> {
            int i = list1.getSelectedIndex();
            if (i != -1 && !e.getValueIsAdjusting()) {
                unit.toggleFirstHalf(i);
                saveUnitData();
                refresh();
            }
        });

        list2.addListSelectionListener(e -> {
            int i = list2.getSelectedIndex();
            if (i != -1 && !e.getValueIsAdjusting()) {
                unit.toggleLastHalf(i);
                saveUnitData();
                refresh();
            }
        });

        topicPanel.add(p1);
        topicPanel.add(p2);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(donut, BorderLayout.CENTER);
        mainPanel.add(topicPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    // ------------------------------------------------------------
    // Save function that merges and writes correct data to file
    // ------------------------------------------------------------
    private void saveUnitData() {
        List<Subject> subjects = FileHandler.loadSubjects();
        for (Subject s : subjects) {
            if (s.getName().equals(subject.getName())) {
                for (Unit u : s.getUnits()) {
                    if (u.getName().equals(unit.getName())) {
                        u.getFirstHalfTopics().clear();
                        u.getFirstHalfTopics().addAll(unit.getFirstHalfTopics());
                        u.getFirstHalfCompleted().clear();
                        u.getFirstHalfCompleted().addAll(unit.getFirstHalfCompleted());
                        u.getLastHalfTopics().clear();
                        u.getLastHalfTopics().addAll(unit.getLastHalfTopics());
                        u.getLastHalfCompleted().clear();
                        u.getLastHalfCompleted().addAll(unit.getLastHalfCompleted());
                    }
                }
            }
        }
        FileHandler.saveSubjects(subjects);
    }

    // Refresh screen safely
    private void refresh() {
        dispose();
        new ProgressTracker(subject, unit).setVisible(true);
    }
}

