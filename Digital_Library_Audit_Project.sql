-- Create Tables
CREATE TABLE Books (
    book_id INT PRIMARY KEY,
    title VARCHAR(100),
    category VARCHAR(50)
);

CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    name VARCHAR(100),
    join_date DATE
);

CREATE TABLE IssuedBooks (
    issue_id INT PRIMARY KEY,
    book_id INT,
    student_id INT,
    issue_date DATE,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES Books(book_id),
    FOREIGN KEY (student_id) REFERENCES Students(student_id)
);

-- Insert Data

INSERT INTO Books VALUES
(1, 'Java Basics', 'Education'),
(2, 'Python Guide', 'Education'),
(3, 'History of India', 'History'),
(4, 'Fiction Story', 'Fiction');

INSERT INTO Students VALUES
(1, 'Ravi', '2020-01-10'),
(2, 'Anu', '2019-05-20'),
(3, 'Kiran', '2018-03-15');

INSERT INTO IssuedBooks VALUES
(1, 1, 1, '2026-03-01', NULL),
(2, 2, 2, '2026-03-20', '2026-03-25'),
(3, 3, 3, '2026-02-01', NULL);

-- Queries

SELECT s.name, b.title, i.issue_date
FROM IssuedBooks i
JOIN Students s ON i.student_id = s.student_id
JOIN Books b ON i.book_id = b.book_id
WHERE i.return_date IS NULL
AND i.issue_date < CURRENT_DATE - INTERVAL 14 DAY;

SELECT b.category, COUNT(*) AS total_borrowed
FROM IssuedBooks i
JOIN Books b ON i.book_id = b.book_id
GROUP BY b.category;

DELETE FROM Students
WHERE student_id NOT IN (
    SELECT DISTINCT student_id FROM IssuedBooks
)
AND join_date < CURRENT_DATE - INTERVAL 3 YEAR;