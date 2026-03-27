# WhatsApp Chatbot Backend

## 📌 Overview
This project simulates a WhatsApp chatbot backend using Spring Boot.

## 🚀 Features
- REST API endpoint `/webhook`
- Accepts JSON input
- Returns automated responses
- Logs incoming messages

## 🛠️ Tech Stack
- Java
- Spring Boot

## 📡 API

POST /webhook

Request:
{
  "message": "hi"
}

Response:
{
  "reply": "Hello 👋"
}

## ▶️ Run Project
mvn spring-boot:run

## 🎯 Purpose
This project demonstrates backend handling of chatbot messages similar to WhatsApp webhook systems.