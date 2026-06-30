package it.futsaltoscana.servlet;

import it.futsaltoscana.dao.RecensioneDAO;
    import it.futsaltoscana.dao.SquadraDAO;
import it.futsaltoscana.model.Recensione;
import it.futsaltoscana.util.JsonUtil;

 import jakarta.servlet.http.HttpServletRequest;
 import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class RecensioniServlet {

    private final RecensioneDAO recensioneDAO = new RecensioneDAO();
    private final SquadraDAO squadraDAO = new SquadraDAO();

    public void handlePost(HttpServletRequest req, HttpServletResponse resp, int squadraId)
            throws IOException {
        try {
            if (!squadraDAO.exists(squadraId)) {
                resp.setStatus(404);
                resp.getWriter().write(JsonUtil.error("Squadra non trovata"));
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(500);
            resp.getWriter().write(JsonUtil.error("Errore interno del server"));
            return;
        }

            StringBuilder body = new StringBuilder();
            try (var reader = req.getReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    body.append(line);
                }
            }

        Recensione rec;
        try {
            rec = JsonUtil.fromJson(body.toString(), Recensione.class);
        } catch (Exception e) {
            resp.setStatus(400);
            resp.getWriter().write(JsonUtil.error("JSON non valido"));
            return;
        }

            if (rec == null || rec.getNome() == null || rec.getNome().isBlank()) {
                resp.setStatus(400);
                resp.getWriter().write(JsonUtil.error("Il campo 'nome' e' obbligatorio"));
                return;
            }
            if (rec.getTesto() == null || rec.getTesto().isBlank()) {
                resp.setStatus(400);
                resp.getWriter().write(JsonUtil.error("Il campo 'testo' e' obbligatorio"));
                return;
            }
            if (rec.getStelle() < 1 || rec.getStelle() > 5) {
                resp.setStatus(400);
                resp.getWriter().write(JsonUtil.error("Il campo 'stelle' deve essere tra 1 e 5"));
                return;
            }

            rec.setSquadraId(squadraId);
            // se i sotto-voti non sono stati inseriti uso il valore delle stelle
            if (rec.getPavimento() < 1 || rec.getPavimento() > 5) rec.setPavimento(rec.getStelle());
            if (rec.getSpogliatoi() < 1 || rec.getSpogliatoi() > 5) rec.setSpogliatoi(rec.getStelle());
            if (rec.getGradinata() < 1 || rec.getGradinata() > 5) rec.setGradinata(rec.getStelle());
            if (rec.getParcheggio() < 1 || rec.getParcheggio() > 5) rec.setParcheggio(rec.getStelle());

            try {
                Recensione created = recensioneDAO.insert(rec);
                resp.setStatus(201);
                resp.getWriter().write(JsonUtil.toJson(created));
            } catch (Exception e) {
                e.printStackTrace();
                resp.setStatus(500);
                resp.getWriter().write(JsonUtil.error("Errore nel salvataggio"));
            }
    }
}
