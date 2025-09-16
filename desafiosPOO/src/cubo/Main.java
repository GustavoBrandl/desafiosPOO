package cubo;

public class Main {

    public static void main(String[] args) {
        
        Cubo cubo = new Cubo();

        cubo.setLado(13.56);
        cubo.setRendimento(1.5);
        cubo.setTipoTinta(3);

        System.out.print(cubo);
    }

}
