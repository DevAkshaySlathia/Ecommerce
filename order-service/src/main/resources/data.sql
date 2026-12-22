
-- Additional Orders (IDs generated from 1)

INSERT INTO orders (order_status, total_amount)
VALUES
    ('PENDING', 89999.00),
    ('CONFIRMED', 149998.00),
    ('DELIVERED', 5999.00),
    ('CANCELLED', 249997.00),
    ('PENDING', 19999.00),
    ('CONFIRMED', 45998.00),
    ('DELIVERED', 125997.00),
    ('PENDING', 8999.00),
    ('CONFIRMED', 189998.00),
    ('CANCELLED', 34999.00),
    ('DELIVERED', 69998.00),
    ('PENDING', 159997.00),
    ('CONFIRMED', 25998.00),
    ('DELIVERED', 99999.00),
    ('CANCELLED', 17997.00);

-- Order Items

INSERT INTO order_item
(product_name, product_price, quantity, order_id)
VALUES
-- Order 1
('Logitech Keyboard', 4999.00, 1, 1),
('Logitech Mouse', 1999.00, 1, 1),
('USB Hub', 39000.00, 1, 1),

-- Order 2
('Samsung Monitor', 25999.00, 2, 2),
('Mechanical Keyboard', 9999.00, 7, 2),

-- Order 3
('Apple Watch', 39999.00, 2, 3),
('Apple Charger', 9999.00, 1, 3),

-- Order 4
('Sony Headphones', 8999.00, 1, 4),

-- Order 5
('MacBook Pro', 149999.00, 1, 5),
('Magic Mouse', 9999.00, 1, 5),
('Laptop Stand', 9999.00, 1, 5),

-- Order 6
('Samsung Tablet', 34999.00, 1, 6),

-- Order 7
('iPhone 16', 69999.00, 1, 7),

-- Order 8
('Dell Laptop', 79999.00, 1, 8),
('Dell Monitor', 19999.00, 1, 8),
('Wireless Mouse', 9999.00, 1, 8),

-- Order 9
('Canon Camera', 25999.00, 1, 9),

-- Order 10
('JBL Speaker', 5999.00, 1, 10),
('Power Bank', 3999.00, 3, 10),

-- Order 11
('OnePlus Phone', 34999.00, 2, 11),

-- Order 12
('iPad Air', 59999.00, 1, 12),
('Apple Pencil', 9999.00, 1, 12),

-- Order 13
('Gaming Monitor', 24999.00, 1, 13),

-- Order 14
('Samsung Galaxy S25', 74999.00, 1, 14),
('Galaxy Buds', 9999.00, 1, 14);
