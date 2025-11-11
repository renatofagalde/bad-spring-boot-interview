INSERT INTO orders (id, created_at, total) VALUES (1, CURRENT_TIMESTAMP, 0);
INSERT INTO order_items (order_id, sku, unit_price, quantity) VALUES (1, 'X1', 10.00, 2);
