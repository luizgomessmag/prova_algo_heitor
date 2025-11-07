// Arthur Santiago Mayolino && Luiz Henrique Gomes
package questao5;

import java.util.Scanner;

public class Questao5 {
    
    public static String calculaEquacaoSegundoGrau(double a, double b, double c){
        double delta = (b * b) - (4 * a * c);
        if(delta < 0){
            return "Não existem raízes reais";
        } else if (delta == 0){
            double x = -b / (2 * a);
            return "Existe uma raiz real: x = " + x;
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            return "As raízes são x1 = " + x1 + " e x2 = " + x2;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Insira os valores de a, b e c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        String resultado = calculaEquacaoSegundoGrau(a, b, c);
        System.out.println(resultado);
    }
    
}
