// TODO 1 e 2: O pacote deve ser dimensao.bidimensional
package dimensao.bidimensional;


// TODO 3 e 4: Declarando a classe com acesso
public class TrianguloRetangulo {


    // TODO 5, 6, 7, 8: Declarando os atributos
    double cateto1;
    double cateto2;
    double hipotenusa;
    double alturaHipotenusa;
    
    
    // TODO 11: Criando os Construtores
    public TrianguloRetangulo() {
    }

    public TrianguloRetangulo(double cateto1, double cateto2, double hipotenusa, double alturaHipotenusa) {
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
        this.hipotenusa = hipotenusa;
        this.alturaHipotenusa = alturaHipotenusa;
    }

    // TODO 9: Criando o método para calcular a área
    public double calcularArea() {
        return (this.hipotenusa * this.alturaHipotenusa) / 2;
    }
    
    // TODO 10: Criando o método para calcular o perímetro
    public double calcularPerimetro() {
        return this.cateto1 + this.cateto2 + this.hipotenusa;
    }

    public void setCateto1(double valor) {
            this.cateto1 = valor;
        
    }

    public void setCateto2(double valor) {
        this.cateto2 = valor;
    }

    public void setHipotenusa(double valor) {
        this.hipotenusa = valor;
    }

    public void setAlturaHipotenusa(double valor) {
        this.alturaHipotenusa = valor;
    }
}