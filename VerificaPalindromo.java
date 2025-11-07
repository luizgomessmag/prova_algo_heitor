// Arthur Santiago Mayolino && Luiz Henrique Gomes

package verificapalindromo;

import java.util.Scanner;

public class VerificaPalindromo {

    public static boolean ehPalindromo(String palavra){
        palavra = palavra.toLowerCase();
        int comprimento = palavra.length();
        if(comprimento <= 1){
            return true;
        } else if(palavra.charAt(0) == palavra.charAt(comprimento - 1)){
            palavra = palavra.substring(1, comprimento - 1);
            return ehPalindromo(palavra);
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Insira uma palavra");
        String palavra = input.nextLine();
        if(ehPalindromo(palavra)){
            System.out.println("A palavra é um palíndromo");
        } else {
            System.out.println("A palavra não é um palíndromo");
        }
        
    }
    
}

