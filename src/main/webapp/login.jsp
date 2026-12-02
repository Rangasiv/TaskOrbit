<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>TaskOrbit - Login</title>
    <link rel="stylesheet" href="styles.css">
      <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body class="login-page">

    <div class="orbit-bg orbit-bg-one"></div>
    <div class="orbit-bg orbit-bg-two"></div>

    <div class="orbit-ring orbit-ring-one"></div>
    <div class="orbit-ring orbit-ring-two"></div>


    <div class="login-wrapper">

        <div class="login-card">

            <div class="login-logo">

                <div class="orbit-logo">
                    T
                </div>

                <span>TaskOrbit</span>

            </div>


            <div class="login-heading">

                <h1>
                    Welcome Back
                </h1>

                <p>
                    Sign in to continue managing your tasks
                </p>

            </div>


            <form action="login" method="post">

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
                            placeholder="Enter your password"
                            required>

                    </div>

                </div>


                <button
                    type="submit"
                    class="login-submit-btn">

                    Login to TaskOrbit

                </button>

            </form>


            <div class="login-register">

                Don't have an account?

                <a href="register.jsp">
                    Create Account
                </a>

            </div>


            <div class="login-footer">

                Secure task management workspace

            </div>

        </div>

    </div>

</body>
</html>