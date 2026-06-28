# Build the Docker image
docker build -t customer-management-service .

# Run locally with H2 (dev profile)
docker run -d -p 8081:8081 customer-management-service

# Run on EC2 with MySQL/Amazon RDS (prod profile)
docker run -d -p 8081:8081 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=your-rds-endpoint.amazonaws.com \
  -e DB_PORT=3306 \
  -e DB_NAME=customer_management_db \
  -e DB_USERNAME=admin \
  -e DB_PASSWORD=your-password \
  customer-management-service