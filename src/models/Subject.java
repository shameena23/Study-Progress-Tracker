package models;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private String name;
    private List<Unit> units;

    public Subject(String name) {
        this.name = name;
        this.units = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Unit> getUnits() { return units; }
    public void addUnit(Unit unit) { units.add(unit); }

    @Override
    public String toString() { return name; }
}
