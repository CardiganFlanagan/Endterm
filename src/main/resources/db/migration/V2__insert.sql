
INSERT INTO t_department (name)
VALUES ('IT'), ('HR'), ('Finance');

INSERT INTO t_skill (code, name)
VALUES
    ('JAVA', 'Java'),
    ('SPR', 'Spring Boot'),
    ('SQL', 'Database SQL');

INSERT INTO t_user (name, age, user_bio, department_id)
VALUES
    ('Marat', 20, 'Software Engineering Student', 1),
    ('Alice', 25, 'HR Specialist', 2),
    ('Bob', 30, 'Financial Analyst', 3);

INSERT INTO t_user_skills (user_id, skill_id)
VALUES
    (1, 1),
    (1, 2),
    (2, 3),
    (3, 3);
