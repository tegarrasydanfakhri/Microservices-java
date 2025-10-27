Microservices Challenge - user-service & public-api
Ports:
- listing-service: assumed running at http://localhost:8081 (provided separately)
- user-service: http://localhost:8082
- public-api: http://localhost:8080

Run with Maven:
1) Start user-service
   cd user-service
   mvn spring-boot:run

2) Start public-api
   cd public-api
   mvn spring-boot:run

Examples:
1) Create a user via public api (JSON)
curl -X POST http://localhost:8080/public-api/users -H "Content-Type: application/json" -d '{"name":"Lorel Ipsum"}'

2) Create a listing via public api (JSON)
curl -X POST http://localhost:8080/public-api/listings -H "Content-Type: application/json" -d '{"userId":1,"listingType":"rent","price":4500}'

3) Alternatively create listing directly on listing-service (as provided in challenge)
curl localhost:8081/listings -XPOST -d userId=1 -d listingType=rent -d price=4500

Notes:
- User-service exposes /users endpoints as form-urlencoded POST and JSON GET responses matching spec.
- Timestamps are generated in microseconds.
- The projects contain no inline comments to ease import into Eclipse.
