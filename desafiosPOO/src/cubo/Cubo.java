package cubo;

import java.lang.Math;

public class Cubo {

    // Constantes
    static double litrosLata = 18.0;
    static double precoTipo1 = 101.90;
    static double precoTipo2 = 212.45;
    static double precoTipo3 = 345.56;

    // Atributos
    double lado = 4.0;
    double rendimento = 2.0;
    int tipoTinta = 1;

    // Construtores
    public Cubo() {
    }

    public Cubo(double lado) {
        setLado(lado);
    }

    public Cubo(double lado, double rendimento) {
        setLado(lado);
        setRendimento(rendimento);
    }

    public Cubo(double lado, double rendimento, int tipoTinta) {
        setLado(lado);
        setRendimento(rendimento);
        setTipoTinta(tipoTinta);
    }

    // Getters e Setters
    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        if (lado > 0) {
            this.lado = lado;
        }
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        if (rendimento > 0) {
            this.rendimento = rendimento;
        }
    }

    public int getTipoTinta() {
        return tipoTinta;
    }

    public void setTipoTinta(int tipoTinta) {
        if (tipoTinta >= 1 && tipoTinta <= 3) {
            this.tipoTinta = tipoTinta;
        }
    }

    // Métodos de cálculo
    public double areaBase() {
        return lado * lado;
    }

    public double areaTotal() {
        return 6 * areaBase();
    }

    public double volume() {
        return lado * lado * lado;
    }

    public double diagonal() {
        return lado * Math.sqrt(3);
    }

    public double litrosNecessarios() {
        return areaTotal() / rendimento;
    }

    public int calculoLatas() {
        return (int) Math.ceil(litrosNecessarios() / litrosLata);
    }

    public double precoLata() {
        if (tipoTinta == 1) return precoTipo1;
        if (tipoTinta == 2) return precoTipo2;
        if (tipoTinta == 3) return precoTipo3;
        return 0;
    }

    public double valorTotal() {
        return calculoLatas() * precoLata();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("a : ").append(getLado());
        builder.append("\nRendimento : ").append(getRendimento());
        builder.append("\nTipo de Tinta : ").append(getTipoTinta());
        builder.append("\n---------------------");
        builder.append("\nArea da Base : ").append(areaBase());
        builder.append("\nArea Total : ").append(areaTotal());
        builder.append("\nVolume : ").append(volume());
        builder.append("\nDiagonal do Cubo : ").append(diagonal());
        builder.append("\nLitros de Tinta : ").append(litrosNecessarios());
        builder.append("\nLatas de Tinta : ").append(calculoLatas());
        builder.append("\nValor Total : ").append(valorTotal());
        return builder.toString();
    }
}
