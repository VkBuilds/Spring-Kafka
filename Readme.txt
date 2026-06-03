1. Generate a New Cluster UUID - You should be at the drive location where \bin resides
.\bin\windows\kafka-storage.bat random-uuid

2. Format the Storage Directory
.\bin\windows\kafka-storage.bat format --standalone -t <<PASTE YOUR UUID HERE>> -c .\config\server.properties

3. Start the Kafka Broker - Keep the terminal open once started
.\bin\windows\kafka-server-start.bat .\config\server.properties

4. Create the Topic - Run this in seperate terminal
.\bin\windows\kafka-topics.bat --create --topic <<YOUR_TOPIC_NAME>> --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

5. Verify/List Active Topics
.\bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092

