package dimensao.bidimensional.exerc01_geometria;

import dimensao.bidimensional.TrianguloRetangulo;

public class Exerc01_Geometria {

    public static void main(String[] args) {
        TrianguloRetangulo t1 = new TrianguloRetangulo();

        t1.setCateto1(3);
        t1.setCateto2(4);
        t1.setHipotenusa(5);
        t1.setAlturaHipotenusa(2.4);

        System.out.println("Calculos para o Triangulo t1:");
        System.out.println("Perimetro: " + t1.calcularPerimetro());
        System.out.println("Area: " + t1.calcularArea());

    }
}