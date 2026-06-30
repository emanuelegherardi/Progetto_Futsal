package it.futsaltoscana.servlet;

import it.futsaltoscana.dao.SquadraDAO;
import it.futsaltoscana.model.Squadra;
import it.futsaltoscana.util.JsonUtil;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// gestisce GET /api/squadre/{id} e POST /api/squadre/{id}/recensioni
public class SquadraDetailServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final SquadraDAO squadraDAO = new SquadraDAO();
    private final RecensioniServlet recensioniHandler = new RecensioniServlet();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        int id = parseId(req.getPathInfo());
        if (id < 0) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write(JsonUtil.error("ID squadra non valido"));
            return;
        }

        try {
            Squadra squadra = squadraDAO.getById(id);
            if (squadra == null) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write(JsonUtil.error("Squadra non trovata"));
                return;
            }
            resp.getWriter().write(JsonUtil.toJson(squadra));
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtil.error("Errore interno del server"));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || !pathInfo.endsWith("/recensioni")) {
            resp.setStatus(404);
            resp.getWriter().write(JsonUtil.error("Endpoint non trovato"));
            return;
        }

        String[] parts = pathInfo.split("/");
        if (parts.length < 3) {
            resp.setStatus(400);
            resp.getWriter().write(JsonUtil.error("ID squadra mancante"));
            return;
        }

        int id;
        try {
            id = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write(JsonUtil.error("ID squadra non valido"));
            return;
        }

        recensioniHandler.handlePost(req, resp, id);
    }

    private int parseId(String pathInfo) {
        if (pathInfo == null || pathInfo.length() < 2) return -1;
        String[] parts = pathInfo.split("/");
        if (parts.length < 2) return -1;
        try {
            return Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
