DB commands 
docker run  -d  --name postgres-db --network amazon-net -p 5432:5432 -e POSTGRES_PASSWORD=root -e POSTGRES_USER=root -e POSTGRES_DB=amazon-like postgres
docker exec -it <id> bash
#entra nel db
psql -U root amazon-like

#DML
amazon-like=# CREATE TABLE product (
id BIGSERIAL PRIMARY KEY,
name VARCHAR(255) NOT NULL,
price NUMERIC(10,2) NOT NULL,
quantity INTEGER NOT NULL
);

immagine docker
docker build -t amazon-like-catalog .

eseguire container
docker run --network amazon-net  -p 8080:8080 amazon-like-catalog

creare network per permettere la connessione tra i 2
docker network create amazon-net


KAFKA
docker run -d \
--name kafka \
--network amazon-net \
-p 9092:9092 \
-e KAFKA_CFG_NODE_ID=1 \
-e KAFKA_CFG_PROCESS_ROLES=controller,broker \
-e KAFKA_CFG_CONTROLLER_QUORUM_VOTERS=1@kafka:9093 \
-e KAFKA_CFG_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093 \
-e KAFKA_CFG_ADVERTISED_LISTENERS=PLAINTEXT://kafka:9092 \
-e KAFKA_CFG_LISTENER_SECURITY_PROTOCOL_MAP=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT \
-e KAFKA_CFG_CONTROLLER_LISTENER_NAMES=CONTROLLER \
-e ALLOW_PLAINTEXT_LISTENER=yes \
apache/kafka:latest