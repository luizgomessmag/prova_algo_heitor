
//Luiz Henrique Gomes && Arthur Santiago Mayolino

package questao3;

import java.util.Scanner;

public class Questao3 {
    
    public static void operacaoPares(int n){
        int total = 0;
        String pares = "Pares: 0";
        for(int i = 1; i <= n; i++){
            if(i % 2 == 0){
                pares += ", " + i;
                total += i;
            }
        }
        System.out.println(pares);
        System.out.println("Soma dos pares: "+total);
    }
    
    public static void operacaoImpares(int n){
        int total = 0;
        if(n > 0){
            total = 1;
        }
        String impares = "Ímpares: 1";
        for(int i = 2; i <= n; i++){
            if(i % 2 != 0){
                impares += ", " + i;
                total += i;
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
