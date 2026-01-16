package kafka

import (
	"encoding/json"
	"log"
	"context"
	"github.com/IBM/sarama"

	"sms-store/model"
	"sms-store/service"
)

func StartConsumer() {
	config := sarama.NewConfig()
	config.Consumer.Return.Errors = true

	brokers := []string{"localhost:9092"}
	topic := "sms-events"
	groupID := "sms-store-group"

	consumerGroup, err := sarama.NewConsumerGroup(brokers, groupID, config)
	if err != nil {
		log.Fatal("Error creating consumer group:", err)
	}

	handler := ConsumerHandler{}
	ctx := context.Background()

	for {
		err = consumerGroup.Consume(ctx, []string{topic}, handler)
		if err != nil {
			log.Println("Error from consumer:", err)
		}
	}
}

type ConsumerHandler struct{}

func (ConsumerHandler) Setup(_ sarama.ConsumerGroupSession) error   { return nil }
func (ConsumerHandler) Cleanup(_ sarama.ConsumerGroupSession) error { return nil }

func (ConsumerHandler) ConsumeClaim(
	session sarama.ConsumerGroupSession,
	claim sarama.ConsumerGroupClaim,
) error {

	for message := range claim.Messages() {
		log.Println("Received message from Kafka")

		var event model.SmsEvent
		err := json.Unmarshal(message.Value, &event)
		if err != nil {
			log.Println("Failed to parse message:", err)
			continue
		}

		err = service.SaveSms(event)
		if err != nil {
			log.Println("Failed to save SMS:", err)
		} else {
			log.Println("SMS saved from Kafka")
		}

		session.MarkMessage(message, "")
	}

	return nil
}
