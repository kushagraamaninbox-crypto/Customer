INSERT INTO customers (
    customer_code,
    first_name,
    last_name,
    email,
    date_of_birth,
    joined_date,
    preferred_language,
    special_assistance,
    test_customer,
    customer_type_id,
    loyalty_level,
    marketing_opt_in,
    day_phone,
    evening_phone,
    mobile_phone,
    prospect,
    recommendation_engine_url
)
VALUES
    ('CUST0001','John','Doe','john.doe@example.com','1990-05-12','2023-01-15','English',FALSE,FALSE,1,'Gold',TRUE,'555-1001','555-2001','555-3001',FALSE,'https://recommend.example.com/customer/CUST0001'),

    ('CUST0002','Jane','Smith','jane.smith@example.com','1988-09-22','2023-02-10','English',FALSE,FALSE,2,'Silver',TRUE,'555-1002','555-2002','555-3002',FALSE,'https://recommend.example.com/customer/CUST0002'),

    ('CUST0003','Michael','Johnson','michael.johnson@example.com','1992-03-18','2023-03-05','English',FALSE,FALSE,1,'Standard',FALSE,'555-1003','555-2003','555-3003',FALSE,'https://recommend.example.com/customer/CUST0003'),

    ('CUST0004','Emily','Brown','emily.brown@example.com','1995-11-08','2023-04-12','Spanish',FALSE,FALSE,3,'Gold',TRUE,'555-1004','555-2004','555-3004',FALSE,'https://recommend.example.com/customer/CUST0004'),

    ('CUST0005','David','Wilson','david.wilson@example.com','1987-07-30','2023-05-20','English',TRUE,FALSE,2,'Platinum',TRUE,'555-1005','555-2005','555-3005',FALSE,'https://recommend.example.com/customer/CUST0005'),

    ('CUST0006','Sarah','Taylor','sarah.taylor@example.com','1993-12-01','2023-06-08','French',FALSE,FALSE,4,'Silver',FALSE,'555-1006','555-2006','555-3006',FALSE,'https://recommend.example.com/customer/CUST0006'),

    ('CUST0007','Daniel','Anderson','daniel.anderson@example.com','1991-04-25','2023-07-18','English',FALSE,FALSE,1,'Standard',TRUE,'555-1007','555-2007','555-3007',FALSE,'https://recommend.example.com/customer/CUST0007'),

    ('CUST0008','Olivia','Thomas','olivia.thomas@example.com','1996-08-14','2023-08-09','German',FALSE,FALSE,3,'Gold',TRUE,'555-1008','555-2008','555-3008',FALSE,'https://recommend.example.com/customer/CUST0008'),

    ('CUST0009','James','Martin','james.martin@example.com','1989-01-19','2023-09-14','English',FALSE,TRUE,2,'Silver',FALSE,'555-1009','555-2009','555-3009',TRUE,'https://recommend.example.com/customer/CUST0009'),

    ('CUST0010','Sophia','Lee','sophia.lee@example.com','1994-06-11','2023-10-01','English',FALSE,FALSE,4,'Platinum',TRUE,'555-1010','555-2010','555-3010',FALSE,'https://recommend.example.com/customer/CUST0010');