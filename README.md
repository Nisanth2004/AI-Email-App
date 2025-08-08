# 📧 AI Email Sender with Groq API

An AI-powered full-stack web application that generates email content from prompts using the [Groq API](https://console.groq.com/docs/quickstart), allows the user to edit the generated content, and sends the email to the desired recipient.

---

## 🚀 Features

- 🔐 Secure API key usage with environment variables  
- 💡 AI-generated email body using Groq (or any LLM API)  
- 📝 Editable generated emails before sending  
- 📩 Email sending functionality via backend endpoint  
- ⚛️ Built with Spring Boot + React  
- ☁️ Deployable via Render / GitHub Actions / Docker (optional)

---

## 🛠️ Tech Stack

| Frontend       | Backend        | Other Tools     |
|----------------|----------------|-----------------|
| React.js       | Spring Boot    | Postman         |
| Axios          | Java Mail API  | IntelliJ IDEA   |
| HTML/CSS       | REST API       | Render (hosted) |
|                | Groq API       | GitHub Actions  |

---

## 📂 Project Structure

```bash
AI-Email-App/
├── EmailApp/                        # Spring Boot backend
│   ├── src/main/java/...           # Java source files
│   ├── src/main/resources/         # application.properties
│   └── pom.xml                     # Maven config
├── client/                         # React frontend
│   ├── src/EmailForm.js            # Main form component
│   ├── src/EmailForm.css           # Styling
│   └── package.json
└── README.md
```

---

## ⚙️ Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/AI-Email-App.git
cd AI-Email-App
```

### 2. Setup Environment Variables

Create a `.env` file or set the environment variables in your system:

#### 👉 For Spring Boot (`EmailApp/src/main/resources/application.properties`):

```properties
groq.api.key=${GROQ_API_KEY}
```

Set in terminal:

```bash
export GROQ_API_KEY=your_groq_key
```

### 3. Run Backend (Spring Boot)

```bash
cd EmailApp
./mvnw spring-boot:run
```

### 4. Run Frontend (React)

```bash
cd client
npm install
npm start
```

The app will open at [http://localhost:3000](http://localhost:3000)

---

## 📦 API Endpoints

### `POST /api/generate`

- Request Body: 
```json
{ "prompt": "Write a follow-up email for an interview" }
```
- Response: AI-generated email content.

### `POST /api/send`

- Request Body: 
```json
{ 
  "to": "abc@example.com", 
  "subject": "Follow-up", 
  "body": "Email content here..." 
}
```
- Response: `200 OK` if sent.

---

## 💡 Example Prompts

- Apologize for a delayed response regarding job offer  
- Write a thank you email for a successful meeting  
- Request for project deadline extension due to health  

---

## ✅ Deployment

The backend is hosted on Render:  
`https://ai-email-latest.onrender.com`

Update your frontend `BASE_URL` accordingly.

---

## 🔐 Security Best Practices

- ✅ Never commit API keys to GitHub  
- ✅ Store secrets in `.env` or environment variables  
- ✅ Use `.gitignore` to exclude sensitive files  

---

## 🙋‍♂️ Author

**Nisanth Selvaraj**  
📧 [LinkedIn](https://www.linkedin.com/in/your-profile)

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).
