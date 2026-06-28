INSERT INTO order_history (
    customer_id,
    order_number,
    order_type_id,
    order_date,
    representative,
    note,
    record_type,
    is_external,
    work_queue_created
)
SELECT
    c.id,
    'ORD-' || c.id || '-1',
    1,
    CURRENT_TIMESTAMP - INTERVAL '30 days',
    'Alice Johnson',
    'Initial customer purchase',
    'INTERNAL',
    FALSE,
    FALSE
FROM customers c;

INSERT INTO order_history (
    customer_id,
    order_number,
    order_type_id,
    order_date,
    representative,
    note,
    record_type,
    is_external,
    work_queue_created
)
SELECT
    c.id,
    'ORD-' || c.id || '-2',
    2,
    CURRENT_TIMESTAMP - INTERVAL '15 days',
    'Bob Smith',
    'Customer updated shipping address',
    'INTERNAL',
    FALSE,
    TRUE
FROM customers c;

INSERT INTO order_history (
    customer_id,
    order_number,
    order_type_id,
    order_date,
    representative,
    note,
    record_type,
    is_external,
    work_queue_created,
    work_queue_reason,
    work_queue_due_date
)
SELECT
    c.id,
    'ORD-' || c.id || '-3',
    3,
    CURRENT_TIMESTAMP - INTERVAL '5 days',
    'Carol Davis',
    'Cancellation requested',
    'EXTERNAL',
    TRUE,
    TRUE,
    'Customer requested refund',
    CURRENT_DATE + INTERVAL '7 days'
FROM customers c;