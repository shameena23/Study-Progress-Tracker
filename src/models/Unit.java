package models;


import java.util.ArrayList;
import java.util.List;

public class Unit {
    private String name;
    private List<String> firstHalfTopics, lastHalfTopics;
    private List<Boolean> firstHalfCompleted, lastHalfCompleted;

    public Unit(String name) {
        this.name = name;
        this.firstHalfTopics = new ArrayList<>();
        this.lastHalfTopics = new ArrayList<>();
        this.firstHalfCompleted = new ArrayList<>();
        this.lastHalfCompleted = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<String> getFirstHalfTopics() { return firstHalfTopics; }
    public List<Boolean> getFirstHalfCompleted() { return firstHalfCompleted; }
    public List<String> getLastHalfTopics() { return lastHalfTopics; }
    public List<Boolean> getLastHalfCompleted() { return lastHalfCompleted; }
    public void addFirstHalfTopic(String topic) { firstHalfTopics.add(topic); firstHalfCompleted.add(false); }
    public void addLastHalfTopic(String topic) { lastHalfTopics.add(topic); lastHalfCompleted.add(false); }
    public void toggleFirstHalf(int idx) { firstHalfCompleted.set(idx, !firstHalfCompleted.get(idx)); }
    public void toggleLastHalf(int idx) { lastHalfCompleted.set(idx, !lastHalfCompleted.get(idx)); }
    public int getTotalTopics() { return firstHalfTopics.size() + lastHalfTopics.size(); }
    public int getCompletedTopics() {
        int c = 0;
        for (Boolean b : firstHalfCompleted) if (b) c++;
        for (Boolean b : lastHalfCompleted) if (b) c++;
        return c;
    }
    public int getProgressPercentage() {
        int total = getTotalTopics();
        return total == 0 ? 0 : (int) ((getCompletedTopics() / (double) total) * 100);
    }
    @Override
    public String toString() { return name; }
}
