package service

import (
	"context"
	"time"

	"sms-store/db"
	"sms-store/model"
)

func SaveSms(event model.SmsEvent) error {
	ctx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
	defer cancel()

	_, err := db.Collection.InsertOne(ctx, event)
	return err
}

func GetMessagesByUser(userId string) ([]model.SmsEvent, error) {
	ctx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
	defer cancel()

	cursor, err := db.Collection.Find(ctx, map[string]string{
		"userId": userId,
	})
	if err != nil {
		return nil, err
	}
	defer cursor.Close(ctx)

	var results []model.SmsEvent
	for cursor.Next(ctx) {
		var sms model.SmsEvent
		if err := cursor.Decode(&sms); err != nil {
			return nil, err
		}
		results = append(results, sms)
	}

	return results, nil
}

func GetAllMessages() ([]model.SmsEvent, error) {
	ctx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
	defer cancel()

	cursor, err := db.Collection.Find(ctx, map[string]interface{}{})
	if err != nil {
		return nil, err
	}
	defer cursor.Close(ctx)

	var results []model.SmsEvent
	for cursor.Next(ctx) {
		var sms model.SmsEvent
		if err := cursor.Decode(&sms); err != nil {
			return nil, err
		}
		results = append(results, sms)
	}

	return results, nil
}

