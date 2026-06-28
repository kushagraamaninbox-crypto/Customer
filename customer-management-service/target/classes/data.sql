-- ============================================
-- Seed Data for Customer Management Microservice
-- ============================================

-- Customer Types
INSERT INTO customer_types (code, description) VALUES
                                                   ('B2C', 'Business to Consumer'),
                                                   ('B2B', 'Business to Business'),
                                                   ('RESELLER', 'Reseller'),
                                                   ('WHOLESALE', 'Wholesale');

-- Order Types
INSERT INTO order_types (code, description) VALUES
                                                ('NEW_ORDER', 'New Order'),
                                                ('ORDER_UPDATE', 'Order Update'),
                                                ('CANCELLATION', 'Order Cancellation'),
                                                ('RETURN_REFUND', 'Return/Refund'),
                                                ('EXCHANGE', 'Exchange');