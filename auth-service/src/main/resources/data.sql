INSERT INTO users (id, email, password, role)
VALUES ('223e4567-e89b-12d3-a456-426614174006', 'testuser@test.com',
        '$2a$12$OUdDRXsVYfyLUQ..E35fu.nIO59yShMfomJJXntyM8Q/RXTZt8BGm', 'ADMIN')
ON CONFLICT (email) DO NOTHING;
