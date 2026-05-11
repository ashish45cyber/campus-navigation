# 🎓 Campus Navigation System

A full-stack web application that finds the **shortest path** between campus locations using **Dijkstra's Algorithm** and **BFS**, visualized as an interactive graph map.

---

## 🛠️ Tech Stack

| Layer      | Technology                          |
|------------|-------------------------------------|
| Backend    | Java 17 + Spring Boot 3.2           |
| Algorithm  | Dijkstra (PriorityQueue) + BFS      |
| Database   | MySQL + Spring Data JPA             |
| Frontend   | HTML + CSS + JavaScript             |
| Graph UI   | vis.js Network                      |

---

## 📁 Project Structure

```
campus-navigation/
├── pom.xml
└── src/main/
    ├── java/com/campus/navigation/
    │   ├── CampusNavigationApplication.java   ← Entry point + seed data
    │   ├── graph/
    │   │   ├── Graph.java         ← Adjacency list graph DSA
    │   │   ├── Dijkstra.java      ← Weighted shortest path (PriorityQueue)
    │   │   ├── BFS.java           ← Fewest-hops path (Queue)
    │   │   └── PathResult.java    ← Result DTO
    │   ├── model/
    │   │   ├── Location.java      ← Campus location entity (node)
    │   │   ├── PathEdge.java      ← Campus path entity (edge)
    │   │   └── NavHistory.java    ← Navigation log entity
    │   ├── repository/            ← JPA repositories
    │   ├── service/
    │   │   └── NavigationService.java  ← Business logic
    │   └── controller/
    │       └── NavigationController.java ← REST API
    └── resources/
        ├── application.properties
        └── static/
            ├── index.html    ← Main navigation page (vis.js graph)
            ├── admin.html    ← Manage locations and paths
            └── history.html  ← Navigation history log
```

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### 1. Configure Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/campus_navigation?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 2. Build & Run
```bash
cd campus-navigation
mvn spring-boot:run
```

### 3. Open in Browser
```
http://localhost:8080
```

The database tables are created automatically on first run.
Default campus data (14 locations, 18 paths) is seeded automatically.

---

## 🗺️ Features

### Navigate Page (`/`)
- Select **From** and **To** campus locations
- Choose algorithm: **Dijkstra** or **BFS**
- Click **Find Shortest Path** → path highlighted on graph
- Click **Compare Algorithms** → side-by-side comparison modal
- Graph shows all campus locations as colour-coded nodes

### Admin Page (`/admin.html`)
- **Add/Delete** campus locations (name, type, x/y position)
- **Add/Delete** paths between locations (with distance in meters)
- Changes reflect immediately in the routing engine

### History Page (`/history.html`)
- Full log of every navigation query
- Shows: algorithm used, path taken, distance, compute time
- Filter by algorithm type
- Stats: total queries, algorithm breakdown, average distance

---

## 🧠 Algorithms Explained

### Dijkstra's Algorithm
- **Finds**: Minimum total distance path
- **Data Structure**: `PriorityQueue<NodeDistance>` (min-heap)
- **Time Complexity**: O((V + E) log V)
- **Best for**: Real-world navigation (distances matter)

### BFS (Breadth-First Search)
- **Finds**: Path with fewest intermediate stops
- **Data Structure**: `Queue<String>` (FIFO)
- **Time Complexity**: O(V + E)
- **Best for**: Comparing vs Dijkstra, unweighted scenarios

---

## 🎨 Default Campus Locations

| Location        | Type     |
|----------------|----------|
| Main Gate       | Entrance |
| Admin Block     | Admin    |
| Library         | Academic |
| Canteen         | Facility |
| CS Department   | Academic |
| Mechanical Dept | Academic |
| Electrical Dept | Academic |
| Hostel A        | Hostel   |
| Hostel B        | Hostel   |
| Sports Ground   | Facility |
| Medical Center  | Facility |
| Parking         | Facility |
| Auditorium      | Facility |
| Staff Room      | Admin    |

---

## 📡 REST API Reference

| Method | Endpoint             | Description                        |
|--------|---------------------|------------------------------------|
| GET    | `/api/graph-data`   | Graph nodes + edges for vis.js     |
| GET    | `/api/locations`    | All campus locations                |
| POST   | `/api/locations`    | Add a location                     |
| DELETE | `/api/locations/{id}` | Remove a location               |
| GET    | `/api/edges`        | All campus paths                    |
| POST   | `/api/edges`        | Add a path                         |
| DELETE | `/api/edges/{id}`   | Remove a path                      |
| POST   | `/api/navigate`     | Find path (single algorithm)       |
| POST   | `/api/compare`      | Compare Dijkstra vs BFS            |
| GET    | `/api/history`      | Navigation history                 |
| DELETE | `/api/history`      | Clear all history                  |

---

## 📬 Customise For Your Campus

1. Clear default data from the **Admin panel**
2. Add your actual campus locations with real names
3. Add paths between them with measured distances (in meters)
4. The routing engine will work instantly with your data!

---

Built with ❤️ using Java DSA + Spring Boot
