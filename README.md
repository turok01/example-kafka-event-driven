From: https://habr.com/ru/articles/958450/

docker-compose up -d

Kafka-UI:
http://localhost:8086/

mvn clean install for all modules

cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd order-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run



cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd inventory-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run


#8083
cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd analytics-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run

cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd analytics-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8093


#8082
cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd notification-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run

cd C:\Users\DIL\IdeaProjects\springcloud\example-kafka-event-driven
cd notification-service
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8092