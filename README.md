# 🤖 AI Java Chatbot

A Java-based AI chatbot developed using Natural Language Processing (NLP),
keyword-based intent detection, a rule-based knowledge base, and Java Swing GUI.

## 📌 Project Overview

This project is an interactive chatbot application developed in Java.

The chatbot accepts user questions through a graphical user interface and
generates appropriate responses based on detected user intent.

The project demonstrates concepts of:

- Java Programming
- Object-Oriented Programming
- NLP Preprocessing
- Intent Detection
- Rule-Based AI
- Knowledge Base
- GUI Development using Java Swing

## 🚀 Features

- Interactive graphical user interface
- Real-time chatbot conversation
- NLP-based text preprocessing
- Keyword-based intent detection
- Rule-based response generation
- Knowledge base for frequently asked questions
- Supports multiple technical topics
- Handles unknown questions
- Empty input validation
- Clear chat functionality
- Automatic chat scrolling
- Timestamp for messages

## 🧠 Topics Supported

The chatbot currently provides information about:

- Java
- OOP
- Python
- Artificial Intelligence
- Machine Learning
- Natural Language Processing
- DBMS
- SQL
- Data Structures and Algorithms
- Operating Systems
- Web Development
- HTML
- CSS

## 🏗️ Project Architecture

```text
                     User
                       |
                       v
              +----------------+
              | ChatbotGUI.java|
              +-------+--------+
                      |
                      v
              +----------------+
              |  Chatbot.java  |
              +-------+--------+
                      |
                      v
            +--------------------+
            | NLPProcessor.java  |
            +---------+----------+
                      |
                  Intent
                      |
                      v
          +-------------------------+
          | ResponseGenerator.java |
          +-----------+-------------+
                      |
                      v
            +--------------------+
            | KnowledgeBase.java |
            +---------+----------+
                      |
                      v
                   Response