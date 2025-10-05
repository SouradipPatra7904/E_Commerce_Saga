#!/bin/bash

# Run this to create necessary topics in your local kafka cluster or set-up

TOPICS=("payment_failed" "payment_completed" "inventory_failed" "order_created" "inventory_reserved")
for topic in "${TOPICS[@]}"; do
  ~/kafka_local/bin/kafka-topics.sh --create --if-not-exists \
    --topic $topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
done
~/kafka_local/bin/kafka-topics.sh --list --bootstrap-server localhost:9092
