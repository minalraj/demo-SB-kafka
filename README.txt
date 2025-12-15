
SB- KAFKA example poc


kafka commands -

1. Starting Zookeeper-
.\bin\windows\zookeeper-server-start.bat .\config\zookeeper.properties


2. Starting the Kafka Server
.\bin\windows\kafka-server-start.bat .\config\server.properties

3. Producing Messages to a Kafka Topic
.\bin\windows\kafka-console-producer.bat --topic <topicNAme> --bootstrap-server localhost:9092

4. Consuming Messages from a Kafka Topic
consumer.bat --topic <topicName> --from-beginning --bootstrap-server localhost:9092


test:
http://localhost:8080/rest/api/producerMsg?message=%22Congrats%20for%20first%20kafka%20implementation!%22

should receive msg in IDE console:
The message received is = "Congrats for first kafka implementation!"
