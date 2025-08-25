CREATE TABLE client
(
    id           BIGINT NOT NULL,
    name         VARCHAR(255),
    email        VARCHAR(255),
    phone_number VARCHAR(255),
    CONSTRAINT pk_client PRIMARY KEY (id)
);

insert into client (id, name, email, phone_number) VALUES (1, 'John Doe', 'john.doe@mail.com', '555-234-123');
insert into client (id, name, email, phone_number) VALUES (2, 'Jane Doe', 'jane.doe@mail.com', '555-234-124');