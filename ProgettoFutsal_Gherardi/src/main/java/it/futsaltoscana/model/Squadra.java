package it.futsaltoscana.model;

import java.util.List;

public class Squadra {

    private int id;
    private String nome;
    private String campo;
    private String citta;
    private String provincia;
    private String colore;
    private String info;

    private int totaleRecensioni;
    private double mediaStelle;
    private double mediaPavimento;
    private double mediaSpogliatoi;
    private double mediaGradinata;
    private double mediaParcheggio;

    private Recensione ultimaRecensione;

    private List<Recensione> recensioni;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCampo() { return campo; }
    public void setCampo(String campo) { this.campo = campo; }

    public String getCitta() { return citta; }
    public void setCitta(String citta) { this.citta = citta; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getColore() { return colore; }
    public void setColore(String colore) { this.colore = colore; }

    public String getInfo() { return info; }
    public void setInfo(String info) { this.info = info; }

    public int getTotaleRecensioni() { return totaleRecensioni; }
    public void setTotaleRecensioni(int totaleRecensioni) { this.totaleRecensioni = totaleRecensioni; }

    public double getMediaStelle() { return mediaStelle; }
    public void setMediaStelle(double mediaStelle) { this.mediaStelle = mediaStelle; }

    public double getMediaPavimento() { return mediaPavimento; }
    public void setMediaPavimento(double mediaPavimento) { this.mediaPavimento = mediaPavimento; }

    public double getMediaSpogliatoi() { return mediaSpogliatoi; }
    public void setMediaSpogliatoi(double mediaSpogliatoi) { this.mediaSpogliatoi = mediaSpogliatoi; }

    public double getMediaGradinata() { return mediaGradinata; }
    public void setMediaGradinata(double mediaGradinata) { this.mediaGradinata = mediaGradinata; }

    public double getMediaParcheggio() { return mediaParcheggio; }
    public void setMediaParcheggio(double mediaParcheggio) { this.mediaParcheggio = mediaParcheggio; }

    public Recensione getUltimaRecensione() { return ultimaRecensione; }
    public void setUltimaRecensione(Recensione ultimaRecensione) { this.ultimaRecensione = ultimaRecensione; }

    public List<Recensione> getRecensioni() { return recensioni; }
    public void setRecensioni(List<Recensione> recensioni) { this.recensioni = recensioni; }
}
