package utils;

import models.*;
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE = "data.txt";
    public static void saveSubjects(List<Subject> subjects) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILE))) {
            for (Subject s : subjects) {
                w.write("SUBJECT:" + s.getName()); w.newLine();
                for (Unit u : s.getUnits()) {
                    w.write("  UNIT:" + u.getName()); w.newLine();
                    for (int i = 0; i < u.getFirstHalfTopics().size(); i++) {
                        w.write("    FIRST:" + u.getFirstHalfTopics().get(i) + ":" + u.getFirstHalfCompleted().get(i)); w.newLine();
                    }
                    for (int i = 0; i < u.getLastHalfTopics().size(); i++) {
                        w.write("    LAST:" + u.getLastHalfTopics().get(i) + ":" + u.getLastHalfCompleted().get(i)); w.newLine();
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
    public static List<Subject> loadSubjects() {
        List<Subject> subjects = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) return subjects;
        try (BufferedReader r = new BufferedReader(new FileReader(FILE))) {
            String line; Subject cs = null; Unit cu = null;
            while ((line = r.readLine()) != null) {
                if (line.startsWith("SUBJECT:")) {
                    cs = new Subject(line.substring(8));
                    subjects.add(cs);
                } else if (line.startsWith("  UNIT:")) {
                    cu = new Unit(line.substring(7));
                    if (cs != null) cs.addUnit(cu);
                } else if (line.startsWith("    FIRST:")) {
                    String[] p = line.substring(10).split(":");
                    if (cu != null && p.length == 2) {
                        cu.addFirstHalfTopic(p[0]);
                        if (p[1].equals("true")) cu.toggleFirstHalf(cu.getFirstHalfTopics().size() - 1);
                    }
                } else if (line.startsWith("    LAST:")) {
                    String[] p = line.substring(9).split(":");
                    if (cu != null && p.length == 2) {
                        cu.addLastHalfTopic(p[0]);
                        if (p[1].equals("true")) cu.toggleLastHalf(cu.getLastHalfTopics().size() - 1);
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return subjects;
    }
}
