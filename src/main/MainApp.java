package main;

import model.DSAProblem;
import database.DatabaseManager;
import service.AnalyzerService;
import java.util.List;
import java.util.Map;

/**
 * Main application entry point for DSA Tracer
 */
public class MainApp {
    private DatabaseManager dbManager;
    private AnalyzerService analyzerService;
    
    public MainApp() {
        dbManager = new DatabaseManager();
        analyzerService = new AnalyzerService(dbManager);
    }
    
    public void run() {
        System.out.println("=== DSA Tracer Application ===");
        System.out.println();
        
        // Example: Add a sample problem
        DSAProblem sampleProblem = new DSAProblem(
            "Two Sum",
            "Find two numbers that add up to a target value",
            "Easy",
            "Array"
        );
        sampleProblem.setSolution("Use hash map for O(n) solution");
        sampleProblem.setTimeComplexity(1); // O(n)
        sampleProblem.setSpaceComplexity(1); // O(n)
        sampleProblem.setStatus("solved");
        
        dbManager.insertProblem(sampleProblem);
        
        // Display all problems
        displayAllProblems();
        
        // Display statistics
        displayStatistics();
        
        // Clean up
        dbManager.close();
    }
    
    private void displayAllProblems() {
        System.out.println("--- All Problems ---");
        List<DSAProblem> problems = dbManager.getAllProblems();
        
        if (problems.isEmpty()) {
            System.out.println("No problems found.");
        } else {
            for (DSAProblem problem : problems) {
                System.out.println(problem);
            }
        }
        System.out.println();
    }
    
    private void displayStatistics() {
        System.out.println("--- Statistics ---");
        
        long total = analyzerService.getTotalCount();
        long solved = analyzerService.getSolvedCount();
        
        System.out.println("Total Problems: " + total);
        System.out.println("Solved: " + solved);
        System.out.println("Completion Rate: " + 
            (total > 0 ? (solved * 100 / total) + "%" : "0%"));
        
        System.out.println("\nBy Difficulty:");
        Map<String, Long> byDifficulty = analyzerService.getProblemsByDifficulty();
        byDifficulty.forEach((difficulty, count) -> 
            System.out.println("  " + difficulty + ": " + count));
        
        System.out.println("\nBy Category:");
        Map<String, Long> byCategory = analyzerService.getProblemsByCategory();
        byCategory.forEach((category, count) -> 
            System.out.println("  " + category + ": " + count));
        
        System.out.println("\nBy Status:");
        Map<String, Long> byStatus = analyzerService.getProblemsByStatus();
        byStatus.forEach((status, count) -> 
            System.out.println("  " + status + ": " + count));
    }
    
    public static void main(String[] args) {
        MainApp app = new MainApp();
        app.run();
    }
}

