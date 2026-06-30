package it.futsaltoscana.model;

import java.time.LocalDateTime;

public class Recensione {

    private long id;
    private int squadraId;
    private String nome;
    private String testo;
    private int stelle;
    private int pavimento;
    private int spogliatoi;
    private int gradinata;
    private int parcheggio;
    private LocalDateTime dataRec;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public int getSquadraId() { return squadraId; }
    public void setSquadraId(int squadraId) { this.squadraId = squadraId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTesto() { return testo; }
    public void setTesto(String testo) { this.testo = testo; }

    public int getStelle() { return stelle; }
    public void setStelle(int stelle) { this.stelle = stelle; }

    public int getPavimento() { return pavimento; }
    public void setPavimento(int pavimento) { this.pavimento = pavimento; }

    public int getSpogliatoi() { return spogliatoi; }
    public void setSpogliatoi(int spogliatoi) { this.spogliatoi = spogliatoi; }

    public int getGradinata() { return gradinata; }
    public void setGradinata(int gradinata) { this.gradinata = gradinata; }

    public int getParcheggio() { return parcheggio; }
    public void setParcheggio(int parcheggio) { this.parcheggio = parcheggio; }

    public LocalDateTime getDataRec() { return dataRec; }
    public void setDataRec(LocalDateTime dataRec) { this.dataRec = dataRec; }
}
