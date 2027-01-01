CREATE TABLE profiles
(
    id              BIGINT NOT NULL PRIMARY KEY,
    bio             TEXT NOT NULL,
    phone_number    VARCHAR(15) NOT NULL,
    date_of_birth   DATE NOT NULL,
    loyalty_points  INT DEFAULT 0 NOT NULL,

    CONSTRAINT profiles_users_id_fk
        FOREIGN KEY (id) REFERENCES users(id)
);
