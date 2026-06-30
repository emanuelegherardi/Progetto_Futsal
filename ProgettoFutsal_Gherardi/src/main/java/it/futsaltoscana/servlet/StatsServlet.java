package it.futsaltoscana.servlet;

import it.futsaltoscana.dao.RecensioneDAO;
import it.futsaltoscana.dao.SquadraDAO;
import it.futsaltoscana.model.PodioEntry;
import it.futsaltoscana.util.JsonUtil;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

// servlet per le statistiche globali
public class StatsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final RecensioneDAO recensioneDAO = new RecensioneDAO();
    private final SquadraDAO squadraDAO = new SquadraDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            int totaleSquadre = squadraDAO.countAll();
            int totaleRecensioni = recensioneDAO.countAll();
            double rawMedia = recensioneDAO.avgGlobale();
            double mediaGlobale = Math.round(rawMedia * 10.0) / 10.0;
            List<PodioEntry> podio = recensioneDAO.getPodio(3);

            StatsResponse stats = new StatsResponse(totaleSquadre, totaleRecensioni, mediaGlobale, podio);
            resp.getWriter().write(JsonUtil.toJson(stats));
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtil.error("Errore interno del server"));
        }
    }

    private static class StatsResponse {
        final int totaleSquadre;
        final int totaleRecensioni;
        final double mediaGlobale;
        final List<PodioEntry> podio;

        StatsResponse(int totaleSquadre, int totaleRecensioni, double mediaGlobale, List<PodioEntry> podio) {
            this.totaleSquadre = totaleSquadre;
            this.totaleRecensioni = totaleRecensioni;
            this.mediaGlobale = mediaGlobale;
            this.podio = podio;
        }
    }
}
