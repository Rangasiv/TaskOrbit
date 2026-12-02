🚀 TaskOrbit – Advanced Java Task Management System

📌 Project Overview

TaskOrbit is a full-stack, JIRA-inspired Task Management System built using Advanced Java (Jakarta EE Servlets, JSP, JDBC) and MySQL.

Designed with a modern, responsive Bootstrap 5 and custom pink-gradient UI, TaskOrbit enables agile teams (Developers, QA, Scrum Masters, Project Managers, and Business Analysts) to register, authenticate securely via HTTP sessions, and create, view, edit, and delete project tasks with story-point estimations.

The project demonstrates how to build a complete web application using:

Java & Jakarta EE Servlets (jakarta.servlet)

JSP (JavaServer Pages)

JDBC (Java Database Connectivity)

MySQL (task_orbit database)

HTML5, CSS3 & Bootstrap 5.3

HTTP Session Management (HttpSession)

DAO (Data Access Object) Design Pattern

MVC (Model-View-Controller) Architecture

The application follows a clean, layered architecture where Servlets act as Controllers, POJOs (Task, User) represent the Model, JSPs render the View, and DAO classes (TaskDAO, UserDAO) handle all JDBC persistence with MySQL.

🎯 Project Objective

The main objective of this project is to build a complete, session-protected Task Management System where team members can:

Register an account with role selection (Developer, QA, Scrum Master, Project Manager, Business Analyst)

Log in and maintain authenticated user sessions (HttpSession)

Create new tasks with title, description, story points, and assignee ID

View all workspace tasks in an interactive, responsive dashboard (task-home.jsp)

Edit and update existing task details (EditTaskServlet & EditTask.jsp)

Delete completed or obsolete tasks with confirmation (DeleteTaskServlet)

Log out securely by invalidating the active session (LogoutServlet)

🏗️ Architecture

The project follows the MVC + DAO Layered Architecture with Session-Based Authentication.

                    USER (Browser)
                          |
                          ↓
            ┌───────────────────────────┐
            │     VIEW (JSP & CSS)      │
            │ index.jsp | login.jsp     │
            │ register.jsp | styles.css │
            │ task-home.jsp | EditTask  │
            └───────────────────────────┘
                          |
                          ↓
            ┌───────────────────────────┐
            │   CONTROLLER (Servlets)   │
            │ LoginUserServlet (/login) │
            │ RegisterUserServlet       │
            │ TaskHomeServlet           │
            │ CreateTaskServlet         │
            │ EditTaskServlet           │
            │ DeleteTaskServlet         │
            │ LogoutServlet             │
            └───────────────────────────┘
                          |
                          ↓
            ┌───────────────────────────┐
            │       MODEL (POJOs)       │
            │ Task | User | Project     │
            └───────────────────────────┘
                          |
                          ↓
            ┌───────────────────────────┐
            │        DAO LAYER          │
            │  TaskDAO   |   UserDAO    │
            └───────────────────────────┘
                          |
                          ↓
            ┌───────────────────────────┐
            │   JDBC (DBConnection)     │
            └───────────────────────────┘
                          |
                          ↓
            ┌───────────────────────────┐
            │    MySQL (task_orbit)     │
            │   Tables: users, tasks    │
            └───────────────────────────┘



🛠️ Technologies Used

Technology

Purpose

Java (JDK)

Core backend application logic

Jakarta Servlets

Request routing, form handling & session control

JSP

Dynamic server-side HTML rendering

HTML5 & CSS3

Custom glassmorphism & pink-orbit UI (styles.css)

Bootstrap 5.3

Responsive grid, tables, badges & buttons

JDBC

Direct relational database connectivity

MySQL

Persistent storage (task_orbit database)

Apache Tomcat

Jakarta EE Servlet container / Web Server

MVC + DAO Pattern

Separation of UI, business logic & SQL queries

📂 Project Structure

TaskOrbit [repositoryTaskOrbit]
│
├── src/main
│   ├── java/com/taskorbit
│   │   │
│   │   ├── controller
│   │   │   ├── CreateTaskServlet.java      # POST /CreateTaskServlet (Add task)
│   │   │   ├── DeleteTaskServlet.java      # GET  /DeleteTaskServlet (Remove task)
│   │   │   ├── EditTaskServlet.java        # GET/POST /EditTaskServlet (Load & update)
│   │   │   ├── LoginUserServlet.java       # POST /login (Authenticate & set session)
│   │   │   ├── LogoutServlet.java          # GET  /LogoutServlet (Invalidate session)
│   │   │   ├── RegisterUserServlet.java    # POST /register (Create user account)
│   │   │   └── TaskHomeServlet.java        # GET  /TaskHomeServlet (Fetch all tasks)
│   │   │
│   │   ├── dao
│   │   │   ├── TaskDAO.java                # CRUD JDBC operations for tasks table
│   │   │   └── UserDAO.java                # User registration & login validation
│   │   │
│   │   ├── model
│   │   │   ├── Task.java                   # Task POJO (id, name, desc, points, assignee)
│   │   │   └── User.java                   # User POJO (id, username, email, password, role)
│   │   │
│   │   └── util
│   │       └── DBConnection.java           # MySQL JDBC Connection factory
│   │
│   └── webapp
│       ├── META-INF/MANIFEST.MF
│       ├── WEB-INF/lib/                    # MySQL Connector & Jakarta dependencies
│       ├── index.jsp                       # Landing welcome page
│       ├── login.jsp                       # User login form
│       ├── register.jsp                    # User registration form with role selector
│       ├── task-home.jsp                   # Main task dashboard & table view
│       ├── create-task.jsp                 # New task creation form
│       ├── EditTask.jsp                    # Pre-filled task edit form
│       └── styles.css                      # Custom TaskOrbit styling
│
├── .classpath
├── .gitignore
└── README.md



🔄 End-to-End Application Workflow

1. Authentication & Dashboard Flow

User (index.jsp)
  ├──→ Register (register.jsp) ──→ POST /register ──→ UserDAO.registerUser() ──→ MySQL (users)
  └──→ Login (login.jsp)       ──→ POST /login    ──→ UserDAO.validateUser() ──→ Sets HttpSession
                                                                                       │
                                                                                       ↓
                                                                           GET /TaskHomeServlet
                                                                                       │
                                                                                       ↓
                                                                           TaskDAO.getAllTasks()
                                                                                       │
                                                                                       ↓
                                                                           Renders task-home.jsp



2. Task CRUD Flow

Create Task (create-task.jsp) ──→ POST /CreateTaskServlet ──→ TaskDAO.createTask()     ──→ /TaskHomeServlet
Edit Click (task-home.jsp)    ──→ GET  /EditTaskServlet   ──→ TaskDAO.findTaskById()   ──→ EditTask.jsp
Update Form (EditTask.jsp)    ──→ POST /EditTaskServlet   ──→ TaskDAO.editTask()       ──→ /TaskHomeServlet
Delete Click (task-home.jsp)  ──→ GET  /DeleteTaskServlet ──→ TaskDAO.deleteTaskById() ──→ /TaskHomeServlet



🎮 Servlets & URL Mappings

Servlet Class

URL Pattern

HTTP Method

Responsibility

RegisterUserServlet

/register

POST

Registers a new user with username, email, password, and agile role

LoginUserServlet

/login

POST

Validates credentials via UserDAO and stores user in HttpSession

TaskHomeServlet

/TaskHomeServlet

GET

Verifies active session, fetches all tasks via TaskDAO, forwards to task-home.jsp

CreateTaskServlet

/CreateTaskServlet

POST

Parses task parameters, instantiates Task, saves to DB, redirects to TaskHomeServlet

EditTaskServlet

/EditTaskServlet

GET / POST

GET loads task by taskId into EditTask.jsp; POST saves updated task details

DeleteTaskServlet

/DeleteTaskServlet

GET

Deletes task by taskId and redirects back to TaskHomeServlet

LogoutServlet

/LogoutServlet

GET

Invalidates current HttpSession and redirects to login.jsp

Code Highlight: CreateTaskServlet.java

@WebServlet("/CreateTaskServlet")
public class CreateTaskServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        String taskName = req.getParameter("taskName");
        int storyPoints = Integer.parseInt(req.getParameter("storyPoints"));
        String assignedTo = req.getParameter("assignedTo");
        String taskDescription = req.getParameter("taskDescription");

        Task task = new Task(taskName, taskDescription, storyPoints, assignedTo);

        TaskDAO taskdao = new TaskDAO();
        boolean status = taskdao.createTask(task);

        if (status) {
            resp.sendRedirect("TaskHomeServlet");
        } else {
            resp.sendRedirect("create-task.jsp");
        }
    }
}



🗄️ MySQL Database Setup

Step 1 – Create & Select Database

CREATE DATABASE task_orbit;
USE task_orbit;



Step 2 – Create users Table

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL
);



Step 3 – Create tasks Table

CREATE TABLE tasks (
    task_id INT PRIMARY KEY AUTO_INCREMENT,
    task_name VARCHAR(150) NOT NULL,
    task_description VARCHAR(500),
    story_points INT NOT NULL,
    assigned_to VARCHAR(100)
);



📊 Sample SQL Data

-- Sample Users
INSERT INTO users (username, email, password, role) VALUES
('Ranga', 'ranga@taskorbit.com', 'ranga123', 'Developer'),
('Priya', 'priya@taskorbit.com', 'priya123', 'Scrum Master');

-- Sample Tasks
INSERT INTO tasks (task_name, task_description, story_points, assigned_to) VALUES
('Authentication Module', 'Implement session-based user login and registration', 5, '1'),
('Task Dashboard UI', 'Design responsive task table with Bootstrap 5 and custom CSS', 8, '2');



🔌 JDBC Database Configuration

Configured in src/main/java/com/taskorbit/util/DBConnection.java:

public class DBConnection {
    Connection con = null;

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/task_orbit",
                "root",
                "root"
            );
        } catch (Exception e) {
            System.out.println(e);
        }
        return con;
    }
}



Parameter

Value

Driver

com.mysql.cj.jdbc.Driver

JDBC URL

jdbc:mysql://localhost:3306/task_orbit

Username

root

Password

root

🧩 DAO Layer Overview

TaskDAO.java

Encapsulates all SQL operations on the tasks table using PreparedStatement:

createTask(Task task) – Executes INSERT INTO tasks ...

getAllTasks() – Executes SELECT * FROM tasks and returns List<Task>

findTaskById(int taskId) – Executes SELECT * FROM tasks WHERE task_id=?

editTask(Task task) – Executes UPDATE tasks SET ... WHERE task_id=?

deleteTaskById(int taskId) – Executes DELETE FROM tasks WHERE task_id=?

UserDAO.java

Encapsulates user account operations on the users table:

registerUser(User user) – Inserts new user credentials and role into users

validateUser(User user) – Verifies email and password during login

📋 CRUD & Agile Workflow

Operation

Servlet / JSP

SQL Query

Create

create-task.jsp → CreateTaskServlet

INSERT INTO tasks ...

Read

TaskHomeServlet → task-home.jsp

SELECT * FROM tasks

Update

EditTaskServlet → EditTask.jsp

UPDATE tasks SET ... WHERE task_id=?

Delete

DeleteTaskServlet

DELETE FROM tasks WHERE task_id=?

CREATE TASK ──→ VIEW ON DASHBOARD ──→ EDIT & ESTIMATE POINTS ──→ DELETE WHEN COMPLETE



🚀 Future Enhancements

🔐 Password Hashing using BCrypt instead of plain-text storage

📌 Task Status & Priority Columns (TODO, IN PROGRESS, CODE REVIEW, DONE)

📁 Multi-Project & Sprint Support utilizing the Project.java model

🔗 Foreign Key Mapping linking assigned_to directly to users(id) and displaying usernames

🔍 Search & Filter Bar on task-home.jsp by assignee or story points

⚡ Spring Boot Migration with Spring Security, JWT, and RESTful APIs

▶️ How to Run the Project

Step 1 – Clone the Repository

git clone https://github.com/Rangasiv/repositoryTaskOrbit.git



Step 2 – Import into Eclipse IDE

Open Eclipse IDE for Enterprise Java and Web Developers.

Go to File → Import → Existing Projects into Workspace and select the TaskOrbit folder.

Step 3 – Setup MySQL Database

Start your MySQL server on port 3306.

Run the CREATE DATABASE task_orbit; and CREATE TABLE SQL scripts above.

Update credentials in DBConnection.java if your MySQL username/password differs from root / root.

Step 4 – Configure Apache Tomcat (Tomcat 10+)

Ensure Apache Tomcat 10.x or 11.x (which supports jakarta.servlet) is configured in Eclipse.

Verify mysql-connector-j.jar is inside src/main/webapp/WEB-INF/lib/.

Step 5 – Run on Server

Right-click the TaskOrbit project → Run As → Run on Server.

Open your browser and navigate to:

http://localhost:8080/TaskOrbit/



🧪 Example Workflow Walkthrough

Landing Page (index.jsp): Click Create Account to navigate to register.jsp.

Register (POST /register): Enter Username (Ranga), Email (ranga@taskorbit.com), Password, and select Role (Developer).

Login (POST /login): Sign in with your registered email and password.

Dashboard (GET /TaskHomeServlet): View the task table and click + Create New Task.

Create Task (POST /CreateTaskServlet): Submit Task Name, Description, Story Points (5), and User ID (1).

Manage Tasks: Use Edit (EditTaskServlet) or Delete (DeleteTaskServlet) directly from the action column.

💼 Resume Description

TaskOrbit – Full-Stack Java Task Management Web Application

Built a JIRA-inspired Task Management System using Java, Jakarta Servlets, JSP, JDBC, MySQL, Bootstrap 5, and custom CSS following the MVC and DAO design patterns. Implemented role-based user registration, HttpSession authentication, and complete task CRUD operations with story-point tracking.

🎤 Interview Explanation

"I built TaskOrbit, a full-stack task management web application using Jakarta EE Servlets, JSP, JDBC, and MySQL following the MVC and DAO design patterns. User authentication is managed using LoginUserServlet, RegisterUserServlet, and HttpSession checks inside TaskHomeServlet to protect the dashboard. All database operations are decoupled into TaskDAO and UserDAO using PreparedStatement to prevent SQL injection, while JSPs and Bootstrap 5 render a responsive interface for creating, viewing, updating, and deleting tasks."

👨‍💻 Author

K. Ranga Shiva Raju

Java Full Stack Developer

Technologies:
Java | Jakarta Servlets | JSP | JDBC | MySQL | Spring Boot | REST APIs | HTML5 | CSS3 | Bootstrap

⭐ Project Tagline

TaskOrbit – Organize Your Orbit. Simple. Organized. Productive.
