package com.rodrigo.eventhub;

public class Evento {

    private String id;
    private String nome;
    private String local;
    private String dataHorario;

    public Evento() {
    }

    public Evento(String id, String nome, String local, String dataHorario) {
        this.id = id;
        this.nome = nome;
        this.local = local;
        this.dataHorario = dataHorario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDataHorario() {
        return dataHorario;
    }

    public void setDataHorario(String dataHorario) {
        this.dataHorario = dataHorario;
    }
}