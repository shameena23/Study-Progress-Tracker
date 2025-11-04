package models;
public class Topic {
    private int id;
    private int unitId;
    private String name;
    private String half; // "First" or "Last"
    private boolean completed;
    private int mark; // Optional: store marks

    public Topic() {}

    public Topic(int id, int unitId, String name, String half, boolean completed, int mark) {
        this.id = id;
        this.unitId = unitId;
        this.name = name;
        this.half = half;
        this.completed = completed;
        this.mark = mark;
    }

    public Topic(int unitId, String name, String half) {
        this.unitId = unitId;
        this.name = name;
        this.half = half;
        this.completed = false;
        this.mark = 0;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getUnitId() { return unitId; }
    public void setUnitId(int unitId) { this.unitId = unitId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getHalf() { return half; }
    public void setHalf(String half) { this.half = half; }
    
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    public int getMark() { return mark; }
    public void setMark(int mark) { this.mark = mark; }

    @Override
    public String toString() {
        return name;
    }
}