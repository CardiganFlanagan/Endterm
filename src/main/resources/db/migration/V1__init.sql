
CREATE TABLE t_department (
                              id SERIAL PRIMARY KEY,
                              name VARCHAR(255) NOT NULL
);

CREATE TABLE t_skill (
                         id SERIAL PRIMARY KEY,
                         code VARCHAR(255),
                         name VARCHAR(255) NOT NULL
);

CREATE TABLE t_user (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        age INT,
                        user_bio VARCHAR(255),
                        department_id INT,
                        username VARCHAR(255),
                        email VARCHAR(255),
                        password VARCHAR(255),
                        role VARCHAR(255),
                        CONSTRAINT fk_user_department
                            FOREIGN KEY (department_id) REFERENCES t_department(id)
);

CREATE TABLE t_user_skills (
                              user_id INT NOT NULL,
                              skill_id INT NOT NULL,
                              PRIMARY KEY (user_id, skill_id),
                              CONSTRAINT fk_skill_user_user
                                  FOREIGN KEY (user_id) REFERENCES t_user(id),
                              CONSTRAINT fk_skill_user_skill
                                  FOREIGN KEY (skill_id) REFERENCES t_skill(id)
);
CREATE TABLE t_permission (
                              id SERIAL PRIMARY KEY,
                              name VARCHAR(255) NOT NULL
);

CREATE TABLE t_user_permissions (
                                    user_id INT NOT NULL,
                                    permission_id INT NOT NULL,
                                    PRIMARY KEY (user_id, permission_id),
                                    CONSTRAINT fk_user_permission_user
                                        FOREIGN KEY (user_id) REFERENCES t_user(id),
                                    CONSTRAINT fk_user_permission_permission
                                        FOREIGN KEY (permission_id) REFERENCES t_permission(id)
);
