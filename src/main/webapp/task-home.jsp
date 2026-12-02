<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.taskorbit.model.User" %>
<%@ page import="java.util.List" %>
<%@ page import="com.taskorbit.model.Task" %>

<%
    User user = (User) session.getAttribute("user");

    List<Task> allTasks = 
    		(List<Task>) request.getAttribute("allTasks");
%>

<!DOCTYPE html>
<html>

<head>

    <title>TaskOrbit - Home</title>

    <link rel="stylesheet"
          href="styles.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body class="login-page">

    <!-- Background Decoration -->

    <div class="orbit-bg orbit-bg-one"></div>
    <div class="orbit-bg orbit-bg-two"></div>

    <div class="orbit-ring orbit-ring-one"></div>
    <div class="orbit-ring orbit-ring-two"></div>


    <!-- Main Container -->

    <div class="container mt-5 mb-5 position-relative"
         style="z-index: 5;">

        <div class="login-card " >


            <!-- Logo -->

            <div class="login-logo">

                <div class="orbit-logo">
                    T
                </div>

                <span>
                    TaskOrbit
                </span>

            </div>


            <!-- Heading -->

            <div class="login-heading">

                <h1>
                    Your Task Orbit
                </h1>

                <p>
                    Manage your tasks and keep your work organized
                </p>

            </div>


            <!-- Create Task -->

            <div class="text-center mb-4">

                <a href="create-task.jsp"
                   class="login-submit-btn d-inline-flex align-items-center justify-content-center text-decoration-none"
                   style="max-width: 220px;">

                    + Create New Task

                </a>

            </div>


            <!-- Task Heading -->

            <div class="mb-3">

                <h4 style="color:#5c183f; font-weight:700;">
                    My Tasks
                </h4>

            </div>


            <!-- Task Table -->

            <div class="table-responsive">

                <table class="table table-hover align-middle">

                    <thead>

                        <tr>

                            <th>
                                Task ID
                            </th>

                            <th>
                                Task Title
                            </th>

                            <th>
                                Description
                            </th>

                            <th>
                                Story Points
                            </th>

                            <th>
                                Assigned To
                            </th>

                            <th>
                                Action
                            </th>

                        </tr>

                    </thead>


                    <tbody>

                    <%
                        if (allTasks != null && !allTasks.isEmpty()) {

                            for (Task task : allTasks) {
                    %>

                        <tr>

                            <td>
                                <%= task.getTaskId() %>
                            </td>


                            <td>
                                <strong>
                                    <%= task.getTaskName() %>
                                </strong>
                            </td>


                            <td>
                                <%= task.getTaskDescription() %>
                            </td>


                            <td>

                                <span class="badge rounded-pill"
                                      style="background:#e83e8c;">

                                    <%= task.getStoryPoints() %>

                                </span>

                            </td>


                            <td>
                                <%= task.getAssignedTo() %>
                            </td>


                            <td>

                                <a href="EditTaskServlet?taskId=<%= task.getTaskId() %>"
                                   class="btn btn-sm btn-outline-primary">

                                    Edit

                                </a>


                                <a href="DeleteTaskServlet?taskId=<%= task.getTaskId() %>"
                                   class="btn btn-sm btn-outline-danger"
                                   onclick="return confirm('Are you sure you want to delete this task?');">

                                    Delete

                                </a>

                            </td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="6"
                                class="text-center py-4">

                                No tasks found.

                            </td>

                        </tr>

                    <%
                        }
                    %>

                    </tbody>

                </table>

            </div>


            <!-- Logout -->

            <div class="text-center mt-4">

                <a href="LogoutServlet"
                   class="btn btn-danger px-4">

                    Logout

                </a>

            </div>


            <!-- Footer -->

            <div class="login-footer">

                Organize your work. Achieve your goals. 💗

            </div>


        </div>

    </div>

</body>

</html>