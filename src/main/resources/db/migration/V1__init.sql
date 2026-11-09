CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(30) NOT NULL UNIQUE,
                       password VARCHAR(80) NOT NULL,
                       email VARCHAR(50) UNIQUE,
                       created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       registration_status VARCHAR(30) NOT NULL,
                       last_login TIMESTAMP,
                       deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE posts (
                       id BIGSERIAL PRIMARY KEY,
                       user_id INTEGER NOT NULL ,
                       title VARCHAR(255) NOT NULL,
                       content TEXT NOT NULL,
                       created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       deleted BOOLEAN NOT NULL DEFAULT false,
                       likes INTEGER NOT NULL  DEFAULT 0,
                       created_by VARCHAR(50),
                       image VARCHAR(2048),
                       comments_count INTEGER NOT NULL DEFAULT 0,
                       FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                       UNIQUE (title)
);

CREATE TABLE roles (
                       id SERIAL PRIMARY KEY,
                       name VARCHAR(50) NOT NULL,
                       user_system_role VARCHAR(64) NOT NULL,
                       active BOOLEAN NOT NULL DEFAULT true,
                       created_by VARCHAR(50) NOT NULL
);

CREATE TABLE users_roles (
                             user_id BIGINT NOT NULL,
                             role_id INT NOT NULL,
                             PRIMARY KEY (user_id, role_id),
                             FOREIGN KEY (user_id) REFERENCES users (id),
                             FOREIGN KEY (role_id) REFERENCES roles (id)
);

CREATE TABLE refresh_token (
                               id SERIAL PRIMARY KEY,
                               token VARCHAR(128) NOT NULL,
                               created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               user_id BIGINT NOT NULL,
                               CONSTRAINT FK_refresh_tokens_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
                               CONSTRAINT refresh_token_UNIQUE UNIQUE (user_id, id)
);

INSERT INTO users (username, password, email, created, updated, registration_status, last_login, deleted) VALUES
                                                                                                              ('super_admin', '$2a$10$7Af8gAHMcmQ1WC9brRZpzeSjaPha3tgwbmpj0RfUirwfFV9F.XTgu', 'superadmin@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('admin', '$2a$10$ysmRqU.mg7HUK6BLmPDQjeb6Rm4G/azFaIP0vtE9rvHE5gvCiKZJ6', 'admin@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('user', '$2a$10$JcFGrXh4K92MojjqXYyKZuzVj6LTW.m6bJCs.hFvNN5J96lUoZRfC', 'user@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('dimka_dk43', '$2a$10$N8h2kW7RpQz1h2n8nXcHLeP3lvqYzD8zG1yo6C8nLzBz3O2pKz8m2e', 'dimka_dk43@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('marina_pronina', '$2a$10$fYsZsVx79JWuKUQJHrW8eOF5BcExEZHtkvUZC3WwKmZzMZmHgSxFq', 'marina.pronina@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('ivan.korol', '$2a$10$eRp9KXxTVmPzRfZlZYO1nOsqz0N3L7UVmKjJ7zW0D6MCYcDkTmheK', 'ivan.korol1988@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('natalia.levchenko', '$2a$10$PbZ1tRsRY1v99lXp3XxDfOxJ0BXo6Os0MvLLS9qOQO2tDqnyj9z9C', 'natalia.levchenko@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('serhii.zhmurko', '$2a$10$BYrYRAOqJm8W7rJ1Gw3hZ.LV6Imd8ZOWC6yEOq6z9kLTuFQQG2xq6', 'serhii.zhmurko@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('demo_user', '$2a$10$D0wRBLQvJK0ThFcMzYtYeO/PxZP9r2FNIsVz0KRWGPnQ9FpMo03VO', 'demo_user@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                                                                                                              ('andrey.stepko', '$2a$10$8R9nE0fzE/R2v2FM7MHdcu8zKZ1Jo5P1mT3ZBzo4jz0wDsnmrNjgu', 'andrey.stepko@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false);

INSERT INTO posts (user_id, title, content, created, updated, deleted, likes, image) VALUES
                                                                                         (1, 'First Post', 'This is content of the first post', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 6, NULL),
                                                                                         (2, 'Second Post', 'This is content of the second post', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 3, NULL),
                                                                                         (3, 'Просто thoughts', 'Now everything’s a bit more chaotic', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 1, NULL),
                                                                                         (4, 'Проверяю создание поста...', 'Хочу купить курс на Udemy, смотрю функционал', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 0, 'https://img.freepik.com/free-photo/batmobile-concept-car-with-neon-lights_23-2151649887.jpg?t=st=1746898168~exp=1746901768~hmac=e79fc2fac562006ddaa9dab869a01734f5e5c00bc616acf562b199ad152fe8a4&w=2000'),
                                                                                         (5, 'Just trying to post', 'Let’s see if this gets saved to the DB))', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 0, 'https://cs14.pikabu.ru/post_img/big/2023/02/13/8/1676296367166243426.png'),
                                                                                         (6, '123 Test Title', 'Content for test post, ignore if found', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 0, NULL);
INSERT INTO roles (name, user_system_role, created_by) VALUES
                                                           ('SUPER_ADMIN', 'SUPER_ADMIN', 'SUPER_ADMIN'),
                                                           ('ADMIN', 'ADMIN', 'SUPER_ADMIN'),
                                                           ('USER', 'USER', 'SUPER_ADMIN');

INSERT INTO users_roles (user_id, role_id) VALUES
                                               (1, 1),
                                               (2, 2),
                                               (3, 3),
                                               (4, 3),
                                               (5, 3),
                                               (6, 3),
                                               (7, 3),
                                               (8, 3),
                                               (9, 2),
                                               (10, 3);
