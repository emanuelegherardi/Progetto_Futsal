-- ============================================================
-- Seed iniziale: 14 squadre Serie C1 Futsal Toscana 2025/26
-- Fonte: pallaalcentro.org
--
-- Per H2 (sviluppo): eseguito automaticamente all'avvio.
-- Per MySQL (produzione): eseguire UNA VOLTA manualmente:
--   mysql -u futsaltoscana -p futsaltoscana < data.sql
--
-- La tabella squadra è READ-ONLY dall'applicazione:
-- non esiste endpoint di inserimento/modifica squadre.
-- ============================================================

INSERT INTO squadra (id, nome, campo, citta, provincia, colore, info) VALUES
  (1,  'San Giovanni',         'PalaSanGiovanni',                       'San Giovanni Valdarno', 'Arezzo',        '#1d5c2c', 'San Giovanni Valdarno (AR)'),
  (2,  'Futsal Sangiovannese', 'CS Sangiovannese',                      'San Giovanni Valdarno', 'Arezzo',        '#1a6b3a', 'San Giovanni Valdarno (AR)'),
  (3,  'Five To Five',         'Palazzetto dello sport Sergio Carlesi', 'Pisa',                  'Pisa',          '#1a3a6b', 'Pisa (PI)'),
  (4,  'Vigor Fucecchio',      'Palazzetto dello Sport',                'Fucecchio',             'Firenze',       '#6b1a1a', 'Fucecchio (FI)'),
  (5,  'Remole',               'CS Remole',                             'Pelago',                'Firenze',       '#1a5c4a', 'Remole, Pelago (FI)'),
  (6,  'Midland Global Sport', 'PalaMidland',                           'Firenze',               'Firenze',       '#4a1a6b', 'Firenze (FI)'),
  (7,  'Timec',                'PalaTimec',                             'Pistoia',               'Pistoia',       '#1a4a5c', 'Pistoia (PT)'),
  (8,  'Monsummano',           'PalaMonsummano',                        'Monsummano Terme',      'Pistoia',       '#6b5a1a', 'Monsummano Terme (PT)'),
  (9,  'Atletico 2001',        'CS Atletico',                           'Prato',                 'Pistoia',       '#1a3a1a', 'Prato (PO)'),
  (10, 'Cus Pisa',             'Centro Universitario Sportivo',         'Pisa',                  'Pisa',          '#003d7a', 'Pisa (PI)'),
  (11, 'Futsal Lucchese',      'PalaLucchese',                          'Lucca',                 'Lucca',         '#1a1a6b', 'Lucca (LU)'),
  (12, 'Virtus Poggibonsi',    'PalaPoggibonsi',                        'Poggibonsi',            'Siena',         '#3a1a6b', 'Poggibonsi (SI)'),
  (13, 'La Sorba Casciano',    'PalaCasciano',                          'Casciano di Murlo',     'Siena',         '#5c3a1a', 'Casciano di Murlo (SI)'),
  (14, 'Città di Massa',       'Palasport Massa',                       'Massa',                 'Massa-Carrara', '#6b1a3a', 'Massa (MS)');
