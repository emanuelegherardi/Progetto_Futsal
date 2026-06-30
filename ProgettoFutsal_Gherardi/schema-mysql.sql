-- ============================================================
-- Schema MySQL per FutsalToscana C1
-- Eseguire PRIMA di data.sql:
--   mysql -u root -p < schema-mysql.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS futsaltoscana
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE futsaltoscana;

-- Tabella squadre: READ-ONLY dall'applicazione.
-- I dati vengono inseriti/modificati solo da DBA via MySQL.
CREATE TABLE IF NOT EXISTS squadra (
    id        INT          NOT NULL,
    nome      VARCHAR(100) NOT NULL,
    campo     VARCHAR(200) NOT NULL,
    citta     VARCHAR(100) NOT NULL,
    provincia VARCHAR(50)  NOT NULL,
    colore    VARCHAR(7)   NOT NULL DEFAULT '#1a7a4a',
    info      VARCHAR(200),
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabella recensioni: scritta dall'applicazione.
CREATE TABLE IF NOT EXISTS recensione (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    squadra_id   INT          NOT NULL,
    nome         VARCHAR(100) NOT NULL,
    testo        TEXT         NOT NULL,
    stelle       INT          NOT NULL,
    pavimento    INT          NOT NULL DEFAULT 0,
    spogliatoi   INT          NOT NULL DEFAULT 0,
    gradinata    INT          NOT NULL DEFAULT 0,
    parcheggio   INT          NOT NULL DEFAULT 0,
    data_rec     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_recensione_squadra
        FOREIGN KEY (squadra_id) REFERENCES squadra(id)
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Indici utili per le query aggregate usate dal backend
CREATE INDEX IF NOT EXISTS idx_recensione_squadra ON recensione(squadra_id);
CREATE INDEX IF NOT EXISTS idx_recensione_data    ON recensione(data_rec DESC);

-- Utente applicativo (opzionale, buona pratica)
-- CREATE USER IF NOT EXISTS 'futsaltoscana'@'localhost' IDENTIFIED BY 'changeme';
-- GRANT SELECT ON futsaltoscana.squadra    TO 'futsaltoscana'@'localhost';
-- GRANT SELECT, INSERT, DELETE ON futsaltoscana.recensione TO 'futsaltoscana'@'localhost';
-- FLUSH PRIVILEGES;
