CREATE TABLE student (
  id VARCHAR(50) PRIMARY KEY,
  name VARCHAR(50)
);

INSERT INTO student(id, name) VALUES (UUID(), 'John Doe');
INSERT INTO student(id, name) VALUES (UUID(), 'Jane Smith');
