public class imc {

    public double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    public String classificarIMC(double imc) {
        if (imc < 18.5) return "IMC abaixo de 18.5 - Abaixo do peso";
        else if (imc < 25) return "IMC entre 18.5 e 25 - Normal";
        else if (imc < 30) return "IMC entre 25 e 30 - Sobrepeso";
        else return "IMC acima de 30 - Obesidade";
    }
}
