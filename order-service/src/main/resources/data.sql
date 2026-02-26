-- Seed data for Order Service

-- Order 1: Customer 1, two items
INSERT INTO orders (customer_id, order_date, status, total)
VALUES (1, '2024-01-15 10:30:00', 'CONFIRMED', 4299.97);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (1, 'LIV-LAPTOP-001', 1, 3499.99);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (1, 'LIV-MOUSE-003', 2, 399.99);

-- Order 2: Customer 2, one item
INSERT INTO orders (customer_id, order_date, status, total)
VALUES (2, '2024-01-16 14:20:00', 'PENDING', 1299.99);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (2, 'LIV-PHONE-005', 1, 1299.99);

-- Order 3: Customer 1, three items
INSERT INTO orders (customer_id, order_date, status, total)
VALUES (1, '2024-02-01 09:15:00', 'DELIVERED', 2149.97);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (3, 'LIV-SHIRT-010', 3, 299.99);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (3, 'LIV-PANTS-012', 2, 450.00);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (3, 'LIV-SHOES-008', 1, 549.99);

-- Order 4: Customer 3, one item
INSERT INTO orders (customer_id, order_date, status, total)
VALUES (3, '2024-02-10 16:45:00', 'SHIPPED', 8999.99);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (4, 'LIV-TV-002', 1, 8999.99);

-- Order 5: Customer 4, two items
INSERT INTO orders (customer_id, order_date, status, total)
VALUES (4, '2024-02-15 11:00:00', 'PENDING', 599.98);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (5, 'LIV-BOOK-020', 2, 199.99);

INSERT INTO order_items (order_id, product_code, quantity, price)
VALUES (5, 'LIV-PEN-025', 4, 49.99);
