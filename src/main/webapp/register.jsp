<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <title>TaskOrbit - Register</title>

    <link rel="stylesheet"
          href="styles.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>


<body class="login-page">

    <!-- Background -->

    <div class="orbit-bg orbit-bg-one"></div>
    <div class="orbit-bg orbit-bg-two"></div>

    <div class="orbit-ring orbit-ring-one"></div>
    <div class="orbit-ring orbit-ring-two"></div>


    <!-- Register -->

    <div class="login-wrapper">

        <div class="login-card register-card">


            <!-- Logo -->

            <div class="login-logo">

                <div class="orbit-logo">
                    T
                </div>

                <span>TaskOrbit</span>

            </div>


            <!-- Heading -->

            <div class="login-heading">

                <h1>
                    Create Account
                </h1>

                <p>
                    Join TaskOrbit and organize your work
                </p>

            </div>


            <!-- Register Form -->

            <form action="register" method="post">


                <!-- Username -->

                <div class="login-form-group">

                    <label>
                        Username
                    </label>

                    <div class="login-input-wrapper">

                        <span class="input-icon">
                            ◉
                        </span>

                        <input
                            type="text"
                            name="username"
                            placeholder="Enter your username"
                            required>

                    </div>

                </div>


                <!-- Email -->

                <div class="login-form-group">

                    <label>
                        Email Address
                    </label>

                    <div class="login-input-wrapper">

                        <span class="input-icon">
                            @
                        </span>

                        <input
                            type="email"
                            name="email"
                            placeholder="Enter your email"
                            required>

                    </div>

                </div>


                <!-- Password -->

                <div class="login-form-group">

                    <label>
                        Password
                    </label>

                    <div class="login-input-wrapper">

                        <span class="input-icon">
                            •
                        </span>

                        <input
                            type="password"
                            name="password"
                            placeholder="Create a password"
                            required>

                    </div>

                </div>


                <!-- Role -->

                <div class="login-form-group">

                    <label>
                        Role
                    </label>

                    <div class="login-input-wrapper">

                        <span class="input-icon">
                            ◆
                        </span>

                        <select
                            name="role"
                            class="register-select"
                            required>

                            <option value="">
                                Select your role
                            </option>

                            <option value="Developer">
                                Developer
                            </option>

                            <option value="QA">
                                QA
                            </option>

                            <option value="Scrum Master">
                                Scrum Master
                            </option>

                            <option value="Project Manager">
                                Project Manager
                            </option>

                            <option value="Business Analyst">
                                Business Analyst
                            </option>

                        </select>

                    </div>

                </div>


                <!-- Register Button -->

                <button
                    type="submit"
                    class="login-submit-btn">

                    Create My TaskOrbit Account

                </button>


            </form>


            <!-- Login -->

            <div class="login-register">

                Already have an account?

                <a href="login.jsp">
                    Login here
                </a>

            </div>


            <!-- Footer -->

            <div class="login-footer">

                Start organizing. Start achieving. 💗

            </div>


        </div>

    </div>

</body>

</html>