package models;

public class Category {
    private int id;
    private String name, type;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
    public String getType() { return type; }
    public void setType(String t) { this.type = t; }

    @Override
    public String toString() { return name; }
}