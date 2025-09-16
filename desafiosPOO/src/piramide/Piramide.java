package piramide;

import java.lang.Math;

public class Piramide {

    static double litrosLata = 18.0;
    static double rendimento = 4.76;
    static double precoTipo1 = 127.90;
    static double precoTipo2 = 258.98;
    static double precoTipo3 = 344.34;

    double ab = 1.0;
    double altura = 1.0;
    int tipoTinta = 1;

    public Piramide() {
    }

    public Piramide(double ab) {
        setAb(ab);
    }

    public Piramide(double ab, double altura) {
        setAb(ab);
        setAltura(altura);
    }

    public Piramide(double ab, double altura, int tipoTinta) {
        setAb(ab);
        setAltura(altura);
        setTipoTinta(tipoTinta);
    }

    public double getAb() {
        return ab;
    }

    public void setAb(double ab) {
        if (ab > 0) {
            this.ab = ab;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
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

    public double calculoA1() {
        return Math.sqrt(Math.pow(ab / 2, 2) + Math.pow(altura, 2));
    }

    public double areaTriangulo() {
        return (ab * calculoA1()) / 2;
    }

    public double areaBase() {
        return ab * ab;
    }

    public double areaTotal() {
        return 4 * areaTriangulo() + areaBase();
    }

    public double volume() {
        return (areaBase() * altura) / 3.0;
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
        builder.append("ab: ").append(getAb());
        builder.append("\nh: ").append(getAltura());
        builder.append("\na1: ").append(calculoA1());
        builder.append("\n---------------------");
        builder.append("\nArea Triângulo: ").append(areaTriangulo());
        builder.append("\nArea Base: ").append(areaBase());
        builder.append("\nArea Total: ").append(areaTotal());
        builder.append("\nTipo de Tinta: ").append(getTipoTinta());
        builder.append("\nLitros: ").append(litrosNecessarios());
        builder.append("\nLatas: ").append(calculoLatas());
        builder.append("\nPreço: ").append(valorTotal());
        builder.append("\nVolume: ").append(volume());
        return builder.toString();
    }
}
