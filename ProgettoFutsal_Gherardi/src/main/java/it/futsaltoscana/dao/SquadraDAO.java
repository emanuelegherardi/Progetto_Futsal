package it.futsaltoscana.dao;

import it.futsaltoscana.db.DBConnection;
import it.futsaltoscana.model.Recensione;
import it.futsaltoscana.model.Squadra;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SquadraDAO {

    // query base con aggregati e ultima recensione
    private static final String BASE_QUERY =
        "SELECT s.id, s.nome, s.campo, s.citta, s.provincia, s.colore, s.info, " +
        "COALESCE(agg.totale, 0) AS totale_recensioni, " +
        "COALESCE(agg.media_stelle, 0) AS media_stelle, " +
        "COALESCE(agg.media_pav, 0) AS media_pavimento, " +
        "COALESCE(agg.media_spo, 0) AS media_spogliatoi, " +
        "COALESCE(agg.media_gra, 0) AS media_gradinata, " +
        "COALESCE(agg.media_par, 0) AS media_parcheggio, " +
        "lr.nome AS ur_nome, " +
        "lr.testo AS ur_testo, " +
        "lr.stelle AS ur_stelle, " +
        "lr.data_rec AS ur_data_rec " +
        "FROM squadra s " +
        "LEFT JOIN ( " +
        "  SELECT squadra_id, " +
        "         COUNT(*)           AS totale, " +
        "         AVG(stelle)        AS media_stelle, " +
        "         AVG(pavimento)     AS media_pav, " +
        "         AVG(spogliatoi)    AS media_spo, " +
        "         AVG(gradinata)     AS media_gra, " +
        "         AVG(parcheggio)    AS media_par " +
        "  FROM recensione GROUP BY squadra_id " +
        ") agg ON agg.squadra_id = s.id " +
        "LEFT JOIN ( " +
        "  SELECT r1.squadra_id, r1.nome, r1.testo, r1.stelle, r1.data_rec " +
        "  FROM recensione r1 " +
        "  WHERE r1.id = ( " +
        "    SELECT MAX(r2.id) FROM recensione r2 WHERE r2.squadra_id = r1.squadra_id " +
        "  ) " +
        ") lr ON lr.squadra_id = s.id ";

    public List<Squadra> getAll(String provincia, String q) throws Exception {
        StringBuilder sql = new StringBuilder(BASE_QUERY);
        List<Object> params = new ArrayList<>();
        boolean hasWhere = false;

        if (provincia != null && !provincia.isBlank()) {
            sql.append("WHERE s.provincia = ? ");
            params.add(provincia);
            hasWhere = true;
        }
        if (q != null && !q.isBlank()) {
            sql.append(hasWhere ? "AND " : "WHERE ");
            sql.append("(s.nome LIKE ? OR s.campo LIKE ? OR s.citta LIKE ?) ");
            String like = "%" + q + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }
        sql.append("ORDER BY s.nome");

        List<Squadra> result = new ArrayList<>();
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapSquadra(rs));
                }
            }
        }
        return result;
    }

    public Squadra getById(int id) throws Exception {
        String sql = BASE_QUERY + "WHERE s.id = ?";
        Squadra squadra = null;

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    squadra = mapSquadra(rs);
                }
            }
        }
        if (squadra == null) return null;

        String recSql = "SELECT * FROM recensione WHERE squadra_id = ? ORDER BY data_rec DESC";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(recSql)) {
            ps.setInt(1, id);
            List<Recensione> recensioni = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    recensioni.add(mapRecensione(rs));
                }
            }
            squadra.setRecensioni(recensioni);
        }
        return squadra;
    }

    public boolean exists(int id) throws Exception {
        String sql = "SELECT 1 FROM squadra WHERE id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int countAll() throws Exception {
        String sql = "SELECT COUNT(*) FROM squadra";
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private Squadra mapSquadra(ResultSet rs) throws SQLException {
        Squadra s = new Squadra();
        s.setId(rs.getInt("id"));
        s.setNome(rs.getString("nome"));
        s.setCampo(rs.getString("campo"));
        s.setCitta(rs.getString("citta"));
        s.setProvincia(rs.getString("provincia"));
        s.setColore(rs.getString("colore"));
        s.setInfo(rs.getString("info"));
        s.setTotaleRecensioni(rs.getInt("totale_recensioni"));
        s.setMediaStelle(rs.getDouble("media_stelle"));
        s.setMediaPavimento(rs.getDouble("media_pavimento"));
        s.setMediaSpogliatoi(rs.getDouble("media_spogliatoi"));
        s.setMediaGradinata(rs.getDouble("media_gradinata"));
        s.setMediaParcheggio(rs.getDouble("media_parcheggio"));

        Timestamp urTs = rs.getTimestamp("ur_data_rec");
        if (urTs != null) {
            Recensione ur = new Recensione();
            ur.setNome(rs.getString("ur_nome"));
            ur.setTesto(rs.getString("ur_testo"));
            ur.setStelle(rs.getInt("ur_stelle"));
            ur.setDataRec(urTs.toLocalDateTime());
            s.setUltimaRecensione(ur);
        }
        return s;
    }

    private Recensione mapRecensione(ResultSet rs) throws SQLException {
        Recensione r = new Recensione();
        r.setId(rs.getLong("id"));
        r.setSquadraId(rs.getInt("squadra_id"));
        r.setNome(rs.getString("nome"));
        r.setTesto(rs.getString("testo"));
        r.setStelle(rs.getInt("stelle"));
        r.setPavimento(rs.getInt("pavimento"));
        r.setSpogliatoi(rs.getInt("spogliatoi"));
        r.setGradinata(rs.getInt("gradinata"));
        r.setParcheggio(rs.getInt("parcheggio"));
        Timestamp ts = rs.getTimestamp("data_rec");
        if (ts != null) r.setDataRec(ts.toLocalDateTime());
        return r;
    }
}
