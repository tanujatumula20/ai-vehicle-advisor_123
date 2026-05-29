# 🚗 AI Vehicle Advisor

A full-stack AI-powered vehicle recommendation web application built with **React + Vite** (frontend) and **Spring Boot + PostgreSQL** (backend).

---

## 📁 Project Structure

```
ai-vehicle-advisor/
├── frontend/               # React + Vite app → deploys to Vercel
│   ├── src/
│   │   ├── components/     # Header, Hero, RecommendationForm, VehicleCard, VehicleGrid, etc.
│   │   ├── pages/
│   │   ├── services/       # vehicleService.js (API calls)
│   │   ├── App.jsx
│   │   └── style.css       # Futuristic dark theme
│   ├── public/
│   ├── index.html
│   ├── vite.config.js
│   ├── .env
│   ├── .env.example
│   ├── package.json
│   └── vercel.json
│
├── backend/                # Spring Boot app → deploys to Render
│   ├── src/main/java/com/aivehicleadvisor/
│   │   ├── config/         # CorsConfig.java
│   │   ├── controller/     # VehicleController.java, HealthController.java
│   │   ├── model/          # Vehicle.java
│   │   ├── repository/     # VehicleRepository.java
│   │   ├── service/        # VehicleService.java, DataSeeder.java
│   │   └── AiVehicleAdvisorApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── Dockerfile
│   ├── render.yaml
│   ├── .env.example
│   └── pom.xml
│
└── README.md
```

---

## 🚀 Local Development

### Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+
- PostgreSQL 15+

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/ai-vehicle-advisor.git
cd ai-vehicle-advisor
```

### 2. Set up PostgreSQL

```sql
CREATE DATABASE aivehicleadvisor;
```

### 3. Run the Backend

```bash
cd backend

# Copy and edit environment variables
copy .env.example .env

# Run with Maven
mvn spring-boot:run
```

Backend starts at: `http://localhost:8080`

### 4. Run the Frontend

```bash
cd frontend

# Install dependencies
npm install

# Copy and edit environment variables
copy .env.example .env

# Start dev server
npm run dev
```

Frontend starts at: `http://localhost:5173`

---

## 🧪 Testing Endpoints

Once the backend is running, test these endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `http://localhost:8080/api/health` | Health check |
| GET | `http://localhost:8080/api/vehicles` | All vehicles |
| GET | `http://localhost:8080/api/vehicles/1` | Vehicle by ID |
| GET | `http://localhost:8080/api/vehicles/count` | Vehicle count |
| GET | `http://localhost:8080/api/vehicles/recommend` | All (no filters) |
| GET | `http://localhost:8080/api/vehicles/recommend?vehicleType=SUV` | Filter by type |
| GET | `http://localhost:8080/api/vehicles/recommend?fuelType=Electric` | Filter by fuel |
| GET | `http://localhost:8080/api/vehicles/recommend?maxPrice=30000` | Filter by budget |
| GET | `http://localhost:8080/api/vehicles/recommend?vehicleType=SUV&fuelType=Hybrid&maxPrice=35000` | Combined filters |

---

## ☁️ Deployment

### Backend → Render

1. Push your code to GitHub
2. Go to [render.com](https://render.com) → **New** → **Blueprint**
3. Connect your GitHub repository
4. Render will detect `render.yaml` and auto-configure:
   - A **Web Service** (Docker) for the Spring Boot app
   - A **PostgreSQL** database
5. After deployment, go to the service **Environment** tab and set:
   - `FRONTEND_URL` = your Vercel frontend URL (e.g. `https://ai-vehicle-advisor.vercel.app`)
6. Copy the backend URL (e.g. `https://ai-vehicle-advisor-backend.onrender.com`)

### Frontend → Vercel

1. Go to [vercel.com](https://vercel.com) → **New Project**
2. Import your GitHub repository
3. Set **Root Directory** to `frontend`
4. Add environment variable:
   - `VITE_API_BASE_URL` = `https://ai-vehicle-advisor-backend.onrender.com/api`
5. Click **Deploy**

---

## 🐳 Docker (Manual)

```bash
cd backend

# Build image
docker build -t ai-vehicle-advisor-backend .

# Run container
docker run -p 8080:8080 \
  -e DATABASE_URL=jdbc:postgresql://host.docker.internal:5432/aivehicleadvisor \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=postgres \
  -e FRONTEND_URL=http://localhost:5173 \
  ai-vehicle-advisor-backend
```

---

## 📤 GitHub Upload Steps

```bash
# 1. Initialize git (from project root)
git init

# 2. Add .gitignore
echo "node_modules/\ndist/\n.env\ntarget/\n*.class" > .gitignore

# 3. Stage all files
git add .

# 4. Initial commit
git commit -m "feat: initial AI Vehicle Advisor full-stack application"

# 5. Add remote (replace with your repo URL)
git remote add origin https://github.com/YOUR_USERNAME/ai-vehicle-advisor.git

# 6. Push
git push -u origin main
```

---

## 🛠️ Build Commands

```bash
# Backend — build JAR
cd backend && mvn clean package -DskipTests

# Frontend — production build
cd frontend && npm run build

# Frontend — preview production build locally
cd frontend && npm run preview
```

---

## 🔧 Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | React 18, Vite 5, CSS3 |
| Backend | Spring Boot 3.2, Java 17 |
| Database | PostgreSQL 15 |
| ORM | Spring Data JPA / Hibernate |
| Frontend Deploy | Vercel |
| Backend Deploy | Render (Docker) |
| Build Tool | Maven 3.9 |

---

## ✨ Features

- 🎨 Modern futuristic dark UI with animated gradients
- 🔍 AI-powered vehicle recommendation engine
- 💰 Budget range filtering (min/max price)
- ⛽ Fuel type filtering (Petrol, Diesel, Electric, Hybrid)
- 👥 Seating capacity filtering
- 🚙 Vehicle type filtering (SUV, Sedan, Truck, Hatchback, Coupe, Van)
- 📱 Fully responsive design
- 🃏 Vehicle cards with image, price, mileage, HP, safety rating
- 🌱 20+ seeded vehicles across all categories
- ⚡ REST API with CORS support
- 🐳 Docker-ready backend
- ☁️ One-click Vercel + Render deployment
