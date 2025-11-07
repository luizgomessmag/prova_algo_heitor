
//Luiz Henrique Gomes && Arthur Santiago Mayolino

package questao3b;

import java.util.Scanner;

public class Questao3b {
    
    public static void operacaoPares(int n){
        int total = 0;
        String pares = "Pares: 0";
        int i = 2;
        int i2 = 2;
        while(i <= n){
            if(i2 % 2 == 0){
                pares += ", " + i2;
                total += i2;
                i++;
                i2++;
            } else {
                i2++;
            }
        }
        System.out.println(pares);
        System.out.println("Soma dos pares: "+total);
    }
    
    public static void operacaoImpares(int n){
        String impares = "Ímpares: 1";
        int i = 2;
        int i2 = 2;
        int total = 1;
        while(i <= n){
            if(i2 % 2 != 0){
                impares += ", " + i2;
                total += i2;
                i++;
                i2++;
            } else {
                i2++;
            }
        }
        System.out.println(impares);
        System.out.println("Soma dos ímpares: "+total);
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("Insira um número: ");
        int num = teclado.nextInt();
        operacaoPares(num);
        operacaoImpares(num);
    }
    
}
