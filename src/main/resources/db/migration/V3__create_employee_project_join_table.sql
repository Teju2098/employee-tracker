CREATE TABLE employee_project (
                                  employee_id BIGINT NOT NULL,
                                  project_id BIGINT NOT NULL,
                                  PRIMARY KEY (employee_id, project_id),
                                  CONSTRAINT fk_employee FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE,
                                  CONSTRAINT fk_project FOREIGN KEY (project_id) REFERENCES project(id) ON DELETE CASCADE
);
