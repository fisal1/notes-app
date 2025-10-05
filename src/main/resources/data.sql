-- ==============================
-- Create Users Table
-- ==============================
CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     user_name VARCHAR(50) NOT NULL UNIQUE
    );

-- ==============================
-- Create Notes Table
-- ==============================
CREATE TABLE IF NOT EXISTS notes (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     title VARCHAR(255) NOT NULL,
    content TEXT,
    user_id BIGINT NOT NULL,
    created_date DATE,
    updated_date DATE,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    );

-- ==============================
-- Insert Sample Users
-- ==============================
INSERT INTO users (id, user_name) VALUES
                                      (1, 'john_doe'),
                                      (2, 'jane_smith');

-- ==============================
-- Insert Sample Notes
-- ==============================
INSERT INTO notes (id, title, content, user_id, created_date, updated_date) VALUES
                                                                                (1, 'Shopping List', 'Milk, Eggs, Bread, Butter', 1, CURDATE(), CURDATE()),
                                                                                (2, 'Meeting Notes', 'Discussed project milestones and deadlines.', 1, CURDATE(), CURDATE()),
                                                                                (3, 'Workout Plan', 'Run 5km, 30 push-ups, 20 squats', 2, CURDATE(), CURDATE()),
                                                                                (4, 'Book Ideas', 'A fantasy novel about time travel.', 2, CURDATE(), CURDATE());
