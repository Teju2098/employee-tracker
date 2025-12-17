CREATE TABLE employee (
                          id BIGSERIAL PRIMARY KEY,
                          first_name VARCHAR(255),
                          last_name VARCHAR(255),
                          email VARCHAR(255),
                          position VARCHAR(255),
                          date_joined DATE,
                          active BOOLEAN NOT NULL
);
