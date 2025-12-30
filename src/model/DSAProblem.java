package model;
/**
 * Represents a Data Structures and Algorithms problem
 */
public class DSAProblem {
    private int id;
    private String title;
    private String description;
    private String difficulty;
    private String category;
    private String solution;
    private int timeComplexity;
    private int spaceComplexity;
    private String status; // e.g., "solved", "in-progress", "not-started"
    
    // Constructors
    public DSAProblem() {
    }
    
    public DSAProblem(String title, String description, String difficulty, String category) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.category = category;
        this.status = "not-started";
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getSolution() {
        return solution;
    }
    
    public void setSolution(String solution) {
        this.solution = solution;
    }
    
    public int getTimeComplexity() {
        return timeComplexity;
    }
    
    public void setTimeComplexity(int timeComplexity) {
        this.timeComplexity = timeComplexity;
    }
    
    public int getSpaceComplexity() {
        return spaceComplexity;
    }
    
    public void setSpaceComplexity(int spaceComplexity) {
        this.spaceComplexity = spaceComplexity;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "DSAProblem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

