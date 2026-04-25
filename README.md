# CampusHelper Full-Stack App

This project turns the uploaded **CampusHelper student mutual-aid proposal** into a working full-stack starter app with:

- **Angular** frontend
- **Spring Boot** backend
- **MongoDB** database
- **Real AI integration** through a live model provider

The design follows the proposal's core goal: a student platform where users can post help requests, browse tasks, accept tasks, and get AI assistance for request summaries and writing help.

## 1) What is included

### Frontend (Angular)
- Landing page / dashboard
- Help request creation form
- Active request list
- Accept-task action
- AI assistant panel

### Backend (Spring Boot)
- REST APIs for CRUD-style help request management
- MongoDB persistence
- AI chat endpoint using Spring AI
- CORS setup for Angular dev server

### Database (MongoDB)
- `help_requests` collection

### Real AI model support
This project is wired for a **real model endpoint**, not fake canned responses.

You can use either:
1. **OpenAI-compatible API** by setting `OPENAI_API_KEY`
2. A local **OpenAI-compatible endpoint** by changing `OPENAI_BASE_URL`

That means you can point it to:
- OpenAI API
- Ollama with an OpenAI-compatible bridge
- another compatible gateway

## 2) Project structure

```text
campushelper-fullstack/
├── backend/
├── frontend/
├── docker-compose.yml
└── README.md
```

## 3) Backend setup

### Requirements
- Java 17+
- Maven 3.9+
- MongoDB running locally or in Docker

### Run MongoDB quickly with Docker
```bash
docker compose up -d mongodb
```

### Configure environment variables

#### Option A: OpenAI API
```bash
export OPENAI_API_KEY=your_key_here
export OPENAI_MODEL=gpt-4.1-mini
export MONGODB_URI=mongodb://localhost:27017/campushelper
```

On Windows PowerShell:
```powershell
$env:OPENAI_API_KEY="your_key_here"
$env:OPENAI_MODEL="gpt-4.1-mini"
$env:MONGODB_URI="mongodb://localhost:27017/campushelper"
```

#### Option B: OpenAI-compatible local endpoint
```bash
export OPENAI_API_KEY=dummy
export OPENAI_BASE_URL=http://localhost:11434
export OPENAI_MODEL=llama3.2
```

If your local model server exposes a different compatible URL shape, update `application.yml` accordingly.

### Start the backend
```bash
cd backend
mvn spring-boot:run
```

Backend runs on:
```text
http://localhost:8080
```

## 4) Frontend setup

### Requirements
- Node.js 20+
- Angular CLI

### Install and run
```bash
cd frontend
npm install
npm start
```

Frontend runs on:
```text
http://localhost:4200
```

## 5) Main API endpoints

### Requests
```http
GET    /api/requests
POST   /api/requests
PUT    /api/requests/{id}
PATCH  /api/requests/{id}/accept
DELETE /api/requests/{id}
```

### AI
```http
POST /api/ai/chat
```

Example body:
```json
{
  "question": "Summarize the open requests and tell me which one seems easiest."
}
```

## 6) Example Mongo document

```json
{
  "title": "Pick up my package from the mail room",
  "description": "Please pick it up before 6 PM and leave it at Dorm A front desk.",
  "category": "Errand",
  "location": "Mail Room",
  "reward": 8,
  "status": "OPEN",
  "postedBy": "Catherine"
}
```

## 7) How the AI feature works

The backend AI service:
1. Reads the latest help requests from MongoDB
2. Builds a request snapshot context
3. Sends that context plus the user's question to a **real model endpoint**
4. Returns the generated answer to Angular

This enables real use cases such as:
- summarizing current open tasks
- recommending tasks to accept
- rewriting unclear task descriptions
- explaining how to use the app

## 8) Good next upgrades

- JWT login for students
- request ownership and user profiles
- filters and search
- request status history
- AI-based title/description auto-suggestions while typing
- vector search / RAG over campus policies or FAQ docs
- image upload for delivery proof
- Dockerized full deployment with Nginx

## 9) Notes

- The code is intended as a strong starter template and may need small dependency/version adjustments depending on your local environment.
- The AI endpoint requires a valid live provider configuration.
- The frontend is implemented with standalone Angular components to keep the example compact.
