package main
import (
	"fmt"
	"net/http"
	"sms-store/kafka"

	"sms-store/db"
	"sms-store/handler"
)

func healthHandler(w http.ResponseWriter, r *http.Request) {
	fmt.Fprintln(w, "SMS Store is running")
}

func main() {
	db.ConnectMongo()

	go kafka.StartConsumer()

	http.HandleFunc("/health", healthHandler)
	http.HandleFunc("/internal/sms", handler.SaveSmsHandler)
	http.HandleFunc("/v1/user/", handler.GetMessagesHandler)
	http.HandleFunc("/v1/messages", handler.GetAllMessagesHandler)


	fmt.Println("Starting SMS Store on port 8081...")
	err := http.ListenAndServe(":8081", nil)
	if err != nil {
		panic(err)
	}
}
