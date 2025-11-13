
INSERT INTO tenants (id, name, domain) VALUES (1, 'Central Library', 'central.local');
INSERT INTO tenants (id, name, domain) VALUES (2, 'City Bookstore', 'city.store');

INSERT INTO books (id, title, author, isbn, stock, price, tenant_id) VALUES (1, 'Clean Code', 'Robert C. Martin', '9780132350884', 5, 499.00, 1);
INSERT INTO books (id, title, author, isbn, stock, price, tenant_id) VALUES (2, 'Effective Java', 'Joshua Bloch', '9780134685991', 3, 799.00, 2);

INSERT INTO users (id, username, role, tenant_id) VALUES (1, 'admin', 'ADMIN', 1);
INSERT INTO users (id, username, role, tenant_id) VALUES (2, 'librarian', 'LIBRARIAN', 1);
INSERT INTO users (id, username, role, tenant_id) VALUES (3, 'customer1', 'CUSTOMER', 2);
