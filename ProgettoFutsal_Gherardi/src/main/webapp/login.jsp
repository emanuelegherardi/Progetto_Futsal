<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true" %>
<%
    // se già loggato non serve stare qui
    String utenteLoggato = (String) session.getAttribute("utente");
    if (utenteLoggato != null) {
        response.sendRedirect(request.getContextPath() + "/api/squadre");
        return;
    }

    String errMsg = null;

    if ("POST".equals(request.getMethod())) {
        String usr = request.getParameter("username");
        String pass = request.getParameter("password");
        if (usr == null) usr = "";
        if (pass == null) pass = "";

        // TODO: spostare le credenziali nel db in futuro
        if ("admin".equals(usr) && "futsal2025".equals(pass)) {
            session.setAttribute("utente", usr);
            response.sendRedirect(request.getContextPath() + "/api/squadre");
            return;
        }
        errMsg = "Username o password non corretti.";
    }
%>
<!DOCTYPE html>
<html lang="it">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login — FutsalToscana</title>
  <style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background: #f5f4f0;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        min-height: 100vh;
    }

    .logo {
        font-family: Tahoma, Arial, sans-serif;
        font-size: 2rem;
        font-weight: 900;
        color: #0f4d2e;
        letter-spacing: 1px;
        margin-bottom: 8px;
        text-transform: uppercase;
    }

    .logo span {
        color: #f0a500;
    }

    .sottotitolo {
        font-size: 0.85rem;
        color: #9a9690;
        margin-bottom: 32px;
    }

    .card {
        background: #fff;
        border-radius: 14px;
        border: 1px solid #e8e6e0;
        padding: 36px 40px;
        width: 100%;
        max-width: 380px;
        box-shadow: 0 4px 20px rgba(0,0,0,0.07);
    }

    .card h2 {
        font-family: Tahoma, Arial, sans-serif;
        font-size: 1.3rem;
        font-weight: 700;
        color: #1e1c18;
        margin: 0 0 24px 0;
        text-transform: uppercase;
        letter-spacing: 0.5px;
    }

    label {
        display: block;
        font-size: 0.78rem;
        font-weight: 600;
        color: #3a3830;
        text-transform: uppercase;
        letter-spacing: 0.5px;
        margin-bottom: 6px;
    }

    input[type="text"],
    input[type="password"] {
        width: 100%;
        box-sizing: border-box;
        padding: 10px 14px;
        border: 1px solid #e8e6e0;
        border-radius: 8px;
        font-family: Arial, sans-serif;
        font-size: 0.95rem;
        color: #1e1c18;
        background: #f5f4f0;
        margin-bottom: 18px;
        outline: none;
        transition: border-color 0.2s;
    }

    input[type="text"]:focus,
    input[type="password"]:focus {
        border-color: #1a7a4a;
        background: #fff;
    }

    .btn-login {
        width: 100%;
        padding: 11px;
        background: #1a7a4a;
        color: #fff;
        border: none;
        border-radius: 8px;
        font-family: Arial, sans-serif;
        font-size: 1rem;
        font-weight: 600;
        cursor: pointer;
        letter-spacing: 0.5px;
        margin-top: 4px;
    }

    .btn-login:hover {
        background: #0f4d2e;
    }

    .errore {
        background: #fdf0f0;
        border: 1px solid #f5c2c2;
        color: #c0392b;
        font-size: 0.85rem;
        padding: 10px 14px;
        border-radius: 8px;
        margin-bottom: 18px;
    }

    .footer-note {
        margin-top: 20px;
        font-size: 0.78rem;
        color: #b0ada8;
        text-align: center;
    }
  </style>
</head>
<body>

  <div class="logo">Futsal<span>Toscana</span></div>
  <p class="sottotitolo">Serie C1 — Area riservata</p>

  <div class="card">
    <h2>Accedi</h2>

    <% if (errMsg != null) { %>
      <div class="errore"><%= errMsg %></div>
    <% } %>

    <form method="post" action="login.jsp">
      <label for="username">Username</label>
      <input type="text" id="username" name="username" placeholder="Inserisci username" autocomplete="off">

      <label for="password">Password</label>
      <input type="password" id="password" name="password" placeholder="Inserisci password">

      <button type="submit" class="btn-login">Entra</button>
    </form>

    <p class="footer-note" style="margin-top:16px">FutsalToscana C1 &mdash; 2025/26</p>
  </div>

</body>
</html>
