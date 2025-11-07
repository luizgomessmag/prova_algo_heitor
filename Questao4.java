// Arthur Santiago Mayolino && Luiz Henrique Gomes

package questao4;

import java.util.Scanner;

public class Questao4 {
    
    public static boolean verificaSenha(String senhaCorreta, String senha){
        if(senha.equals(senhaCorreta)){
            return true;
        } else {
            System.out.println("Senha incorreta. Tente novamente.");
            return false;
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        String senha = "";
        do{
            System.out.println("Insira a senha: ");
            senha = input.nextLine();
        }while(!verificaSenha("java123", senha));
        System.out.println("Senha correta inserida. Bem vindo.");
    }
}
