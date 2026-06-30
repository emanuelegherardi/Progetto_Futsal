package it.futsaltoscana.servlet;

import it.futsaltoscana.dao.SquadraDAO;
import it.futsaltoscana.model.Squadra;
import it.futsaltoscana.util.JsonUtil;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class SquadreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final SquadraDAO squadraDAO = new SquadraDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String provincia = req.getParameter("provincia");
        String q = req.getParameter("q");

        try {
            List<Squadra> squadre = squadraDAO.getAll(provincia, q);
            resp.getWriter().write(JsonUtil.toJson(squadre));
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtil.error("Errore interno del server"));
        }
    }
}
