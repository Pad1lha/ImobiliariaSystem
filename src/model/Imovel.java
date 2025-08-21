package model;

public class Imovel {
    private int id;
    private String endereco;
    private String tipo;
    private double area;
    private double valorAluguel;
    private boolean disponivel;

    public Imovel(int id, String endereco, String tipo, double area, double valorAluguel, boolean disponivel) {
        this.id = id;
        this.endereco = endereco;
        this.tipo = tipo;
        this.area = area;
        this.valorAluguel = valorAluguel;
        this.disponivel = disponivel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public double getValorAluguel() { return valorAluguel; }
    public void setValorAluguel(double valorAluguel) { this.valorAluguel = valorAluguel; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}