-- DSA Tracer Database Schema
-- SQLite Database Schema for storing DSA problems

CREATE TABLE IF NOT EXISTS dsa_problems (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    description TEXT,
    difficulty TEXT CHECK(difficulty IN ('Easy', 'Medium', 'Hard')),
    category TEXT,
    solution TEXT,
    time_complexity INTEGER,
    space_complexity INTEGER,
    status TEXT DEFAULT 'not-started' CHECK(status IN ('not-started', 'in-progress', 'solved')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_difficulty ON dsa_problems(difficulty);
CREATE INDEX IF NOT EXISTS idx_category ON dsa_problems(category);
CREATE INDEX IF NOT EXISTS idx_status ON dsa_problems(status);

-- Example insert statements
-- INSERT INTO dsa_problems (title, description, difficulty, category, solution, time_complexity, space_complexity, status)
-- VALUES ('Two Sum', 'Find two numbers that add up to a target value', 'Easy', 'Array', 'Use hash map', 1, 1, 'solved');

-- INSERT INTO dsa_problems (title, description, difficulty, category, solution, time_complexity, space_complexity, status)
-- VALUES ('Binary Search', 'Search in a sorted array', 'Easy', 'Binary Search', 'Divide and conquer', 2, 1, 'solved');

