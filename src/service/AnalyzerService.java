package service;

import model.DSAProblem;
import database.DatabaseManager;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class for analyzing DSA problems and providing insights
 */
public class AnalyzerService {
    private DatabaseManager dbManager;
    
    public AnalyzerService(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Get statistics about solved problems
     */
    public Map<String, Long> getProblemsByDifficulty() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .collect(Collectors.groupingBy(
                    DSAProblem::getDifficulty,
                    Collectors.counting()
                ));
    }
    
    /**
     * Get problems by category
     */
    public Map<String, Long> getProblemsByCategory() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .collect(Collectors.groupingBy(
                    DSAProblem::getCategory,
                    Collectors.counting()
                ));
    }
    
    /**
     * Get problems by status
     */
    public Map<String, Long> getProblemsByStatus() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .collect(Collectors.groupingBy(
                    DSAProblem::getStatus,
                    Collectors.counting()
                ));
    }
    
    /**
     * Get solved problems count
     */
    public long getSolvedCount() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .filter(p -> "solved".equals(p.getStatus()))
                .count();
    }
    
    /**
     * Get total problems count
     */
    public long getTotalCount() {
        return dbManager.getAllProblems().size();
    }
    
    /**
     * Get average time complexity
     */
    public double getAverageTimeComplexity() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .filter(p -> p.getTimeComplexity() > 0)
                .mapToInt(DSAProblem::getTimeComplexity)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Get average space complexity
     */
    public double getAverageSpaceComplexity() {
        List<DSAProblem> problems = dbManager.getAllProblems();
        return problems.stream()
                .filter(p -> p.getSpaceComplexity() > 0)
                .mapToInt(DSAProblem::getSpaceComplexity)
                .average()
                .orElse(0.0);
    }
}

