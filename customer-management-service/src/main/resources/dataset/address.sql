INSERT INTO customer_addresses (
    customer_id,address_type,street_address,city,state,zip_code,country,is_default)
SELECT
    id,
    'PRIMARY',
    id || ' Main Street',
    CASE MOD(id,5)
        WHEN 0 THEN 'New York'
        WHEN 1 THEN 'Chicago'
        WHEN 2 THEN 'Dallas'
        WHEN 3 THEN 'Seattle'
        ELSE 'Boston'
        END,
    CASE MOD(id,5)
        WHEN 0 THEN 'NY'
        WHEN 1 THEN 'IL'
        WHEN 2 THEN 'TX'
        WHEN 3 THEN 'WA'
        ELSE 'MA'
        END,
    LPAD((10000+id)::text,5,'0'),
    'US',
    TRUE
FROM customers;

INSERT INTO customer_addresses (
    customer_id,address_type,street_address,city,state,zip_code,country,is_default)
SELECT
    id,
    'SHIPPING',
    id || ' Warehouse Road',
    CASE MOD(id,5)
        WHEN 0 THEN 'New York'
        WHEN 1 THEN 'Chicago'
        WHEN 2 THEN 'Dallas'
        WHEN 3 THEN 'Seattle'
        ELSE 'Boston'
        END,
    CASE MOD(id,5)
        WHEN 0 THEN 'NY'
        WHEN 1 THEN 'IL'
        WHEN 2 THEN 'TX'
        WHEN 3 THEN 'WA'
        ELSE 'MA'
        END,
    LPAD((20000+id)::text,5,'0'),
    'US',
    FALSE
FROM customers;