CREATE TABLE project (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(255),
                         description VARCHAR(255),
                         start_date DATE,
                         end_date DATE,
                         status VARCHAR(50)
);
