###  

Required java version: 25

Program consists of a rest api that is connected to an MS SQL Database.
On startup it connects to the database and runs flyway migration scripts.
For testing it servers a Swagger UI in port at url : http://localhost:8081/swagger-ui/index.html

Set your datasource in application properties under spring.datasource.url
Default datasource is run in azure services and is restricted only to certain ips.