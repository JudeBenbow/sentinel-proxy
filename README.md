# Sentinel AI Proxy 🛡️

Sentinel is a Spring Boot-based security gateway designed to intercept and scrub malicious "Prompt Injection" attacks before they reach Large Language Models (LLMs). It acts as a protective layer between the end-user and the AI, ensuring that only safe, sanitized requests are processed.

## ✨ Features
* **Real-time Injection Detection:** Uses advanced Regex-based pattern matching to identify jailbreak attempts and instruction overrides.
* **Risk Scoring:** Dynamically calculates a risk probability score; requests exceeding the **0.7 threshold** are automatically blocked.
* **Persona Enforcement:** Automatically wraps user prompts in a "Security Robot" system persona using LangChain4j.
* **Modern AI Orchestration:** Built with **LangChain4j 1.13.1** and Java 26 for robust, future-proof AI integration.

---

## 🚀 Getting Started

### 1. Prerequisites
* **Java 26:** Ensure you have the latest JDK installed.
* **Maven 3.x:** For dependency management and building.
* **OpenAI API Key:** Required for "Live" mode (Talks to GPT-4o-mini).

### 2. Build the Project
Open your terminal in the project root and run:
```bash
mvn clean install