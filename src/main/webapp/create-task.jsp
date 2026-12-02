<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <title>TaskOrbit - Create Task</title>

    <link rel="stylesheet" href="styles.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body class="login-page">

    <!-- Background decoration -->
    <div class="orbit-bg orbit-bg-one"></div>
    <div class="orbit-bg orbit-bg-two"></div>


    <!-- Create Task Card -->
    <div class="login-card create-task-card">

        <!-- Logo -->
        <div class="login-logo">

            <div class="login-logo-circle">
                T
            </div>

            <span>TaskOrbit</span>

        </div>


        <!-- Heading -->
        <h2 class="login-title">
            Create New Task
        </h2>

        <p class="login-subtitle">
            Add a new task to your workspace
        </p>


        <form action="CreateTaskServlet" method="post">


            <!-- Task Name -->
            <div class="mb-3">

                <label class="login-label">
                    Task Name
                </label>

                <div class="login-input-wrapper">

                    <span class="input-icon">✦</span>

                    <input type="text"
                           name="taskName"
                           placeholder="Enter task name"
                           required>

                </div>

            </div>


            <!-- Task Description -->
            <div class="mb-3">

                <label class="login-label">
                    Task Description
                </label>

                <div class="login-input-wrapper">

                    <span class="input-icon">✎</span>

                    <textarea name="taskDescription"
                              rows="4"
                              placeholder="Enter task description"
                              required></textarea>

                </div>

            </div>


            <!-- Story Points -->
            <div class="mb-3">

                <label class="login-label">
                    Story Points
                </label>

                <div class="login-input-wrapper">

                    <span class="input-icon">★</span>

                    <input type="number"
                           name="storyPoints"
                           placeholder="Enter story points"
                           min="1"
                           required>

                </div>

            </div>


            <!-- Assigned To -->
            <div class="mb-4">

                <label class="login-label">
                    Assigned To
                </label>

                <div class="login-input-wrapper">

                    <span class="input-icon">👤</span>

                    <input type="number"
                           name="assignedTo"
                           placeholder="Enter user ID"
                           required>

                </div>

            </div>


            <!-- Submit -->
            <button type="submit"
                    class="login-submit-btn">

                Create Task →

            </button>

        </form>


        <!-- Back -->
        <div class="login-register">

            <a href="TaskHomeServlet">
                ← Back to Task Home
            </a>

        </div>


        <!-- Footer -->
        <div class="login-footer">

            Organize your work. Achieve your goals. 💗

        </div>

    </div>

</body>

</html>