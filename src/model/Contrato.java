package model;

import java.time.LocalDate;

public class Contrato {
    private int id;
    private int idImovel;
    private int idCliente;
    private double valor;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    public Contrato(int id, int idImovel, int idCliente, double valor, LocalDate dataInicio, LocalDate dataFim) {
        this.id = id;
        this.idImovel = idImovel;
        this.idCliente = idCliente;
        this.valor = valor;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdImovel() { return idImovel; }
    public void setIdImovel(int idImovel) { this.idImovel = idImovel; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
}