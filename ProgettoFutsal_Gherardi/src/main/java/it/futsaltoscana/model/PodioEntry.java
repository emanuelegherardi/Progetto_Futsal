package it.futsaltoscana.model;

public class PodioEntry {

    private int squadraId;
    private String nome;
    private String campo;
    private String citta;
    private String colore;
    private double mediaStelle;
    private int totaleRecensioni;

    public int getSquadraId() { return squadraId; }
    public void setSquadraId(int squadraId) { this.squadraId = squadraId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCampo() { return campo; }
    public void setCampo(String campo) { this.campo = campo; }

    public String getCitta() { return citta; }
    public void setCitta(String citta) { this.citta = citta; }

    public String getColore() { return colore; }
    public void setColore(String colore) { this.colore = colore; }

    public double getMediaStelle() { return mediaStelle; }
    public void setMediaStelle(double mediaStelle) { this.mediaStelle = mediaStelle; }

    public int getTotaleRecensioni() { return totaleRecensioni; }
    public void setTotaleRecensioni(int totaleRecensioni) { this.totaleRecensioni = totaleRecensioni; }
}
