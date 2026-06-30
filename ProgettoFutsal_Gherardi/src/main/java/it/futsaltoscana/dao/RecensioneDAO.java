package it.futsaltoscana.dao;

import it.futsaltoscana.db.DBConnection;
import it.futsaltoscana.model.PodioEntry;
import it.futsaltoscana.model.Recensione;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecensioneDAO {

    public Recensione insert(Recensione rec) throws Exception {
        String sql =
            "INSERT INTO recensione (squadra_id, nome, testo, stelle, pavimento, spogliatoi, gradinata, parcheggio) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, rec.getSquadraId());
            ps.setString(2, rec.getNome());
            ps.setString(3, rec.getTesto());
            ps.setInt(4, rec.getStelle());
            ps.setInt(5, rec.getPavimento());
            ps.setInt(6, rec.getSpogliatoi());
            ps.setInt(7, rec.getGradinata());
            ps.setInt(8, rec.getParcheggio());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    rec.setId(keys.getLong(1));
                }
            }
        }

        // rileggo la riga per prendere data_rec generata dal db
        String fetchSql = "SELECT data_rec FROM recensione WHERE id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(fetchSql)) {
            ps.setLong(1, rec.getId());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Timestamp ts = rs.getTimestamp("data_rec");
                    if (ts != null) rec.setDataRec(ts.toLocalDateTime());
                }
            }
        }
        return rec;
    }

    public int countAll() throws Exception {
        String sql = "SELECT COUNT(*) FROM recensione";
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public double avgGlobale() throws Exception {
        String sql = "SELECT AVG(stelle) FROM recensione";
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                double val = rs.getDouble(1);
                return rs.wasNull() ? 0.0 : val;
            }
            return 0.0;
        }
    }

    public List<PodioEntry> getPodio(int limit) throws Exception {
        String sql =
            "SELECT s.id AS squadra_id, s.nome, s.campo, s.citta, s.colore, " +
            "AVG(r.stelle) AS media_stelle, COUNT(r.id) AS totale_recensioni " +
            "FROM squadra s " +
            "INNER JOIN recensione r ON r.squadra_id = s.id " +
            "GROUP BY s.id, s.nome, s.campo, s.citta, s.colore " +
            "ORDER BY media_stelle DESC, totale_recensioni DESC " +
            "LIMIT ?";

        List<PodioEntry> podio = new ArrayList<>();
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PodioEntry e = new PodioEntry();
                    e.setSquadraId(rs.getInt("squadra_id"));
                    e.setNome(rs.getString("nome"));
                    e.setCampo(rs.getString("campo"));
                    e.setCitta(rs.getString("citta"));
                    e.setColore(rs.getString("colore"));
                    e.setMediaStelle(rs.getDouble("media_stelle"));
                    e.setTotaleRecensioni(rs.getInt("totale_recensioni"));
                    podio.add(e);
                }
            }
        }
        return podio;
    }
}
