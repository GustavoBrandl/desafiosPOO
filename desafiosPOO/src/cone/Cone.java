package cone;
import java.lang.Math;

public class Cone {

	static double pi = 3.14;
	static double rendimento = 3.45;
	static double litrosLata = 18;
	double raio = 3;
	double altura = 5;
	double precoLata = 238.9;
	
    public Cone() {
    }
    public Cone(double raio) {
        setRaio(raio);
    }
    public Cone(double raio, double altura) {
        setRaio(raio);
        setAltura(altura);
    }
    public Cone(double raio, double altura, double precoLata) {
        setRaio(raio);
        setAltura(altura);
        setPrecoLata(precoLata);
    }
	
	public double getRaio() {
		return raio;
	}
	public void setRaio(double raio) {
		if (raio < 0) {
		} else {
			this.raio = raio;
		}
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		if (altura < 0) {
		} else {
			this.altura = altura;
		}
	}
	public double getPrecoLata() {
		return precoLata;
	}
	public void setPrecoLata(double precoLata) {
		this.precoLata = precoLata;
	}
	
	public double calculoGeratriz() {
		double geratriz  = Math.sqrt((raio*raio) + (altura*altura));
		return geratriz;
	}
	
	public double areaFundo() {
		double fundo = pi * (raio * raio);
		return fundo;
	}
	
	public double areaLateral() {
		double lateral = pi * raio * calculoGeratriz();
		return lateral;
	}
	
	public double areaTotal() {
		double total = areaFundo() + areaLateral();
		return total;
	}
	
	public double calculoLitros() {
		double litros = areaTotal() * rendimento;
		return litros;
	}
	
	public int calculoLatas() { 
		double latas = calculoLitros() / litrosLata;
		return (int) Math.ceil(latas);
	}
	
	public double totalPreço() {
		double preco = calculoLatas() * precoLata;
		return preco;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("- Cone\nRaio: ");
		builder.append(getRaio());
		builder.append("\nAltura: ");
		builder.append(getAltura());
		builder.append("\nPreço lata: ");
		builder.append(getPrecoLata());
		builder.append("\n---------------------");
		builder.append("\nGeratriz: ");
		builder.append(calculoGeratriz());
		builder.append("\nArea do fundo: ");
		builder.append(areaFundo());
		builder.append("\nArea Lateral Cone: ");
		builder.append(areaLateral());
		builder.append("\nArea Total: ");
		builder.append(areaTotal());
		builder.append("\n---------------------");
		builder.append("\nLitros: ");
		builder.append(calculoLitros());
		builder.append("\nLatas: ");
		builder.append(calculoLatas());
		builder.append("\nPreço total: ");
		builder.append(totalPreço());
		return builder.toString();
	}
	
	
	
}
