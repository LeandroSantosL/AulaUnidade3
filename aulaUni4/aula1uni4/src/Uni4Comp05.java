/* Escreva um programa que valide um cupom de desconto em formato de texto. 
Leia o nome do cupom digitado pelo usuário. 
Se o cupom for exatamente igual a "SOUFURB", 
o programa deve exibir a mensagem: "Desconto de 15% aplicado com sucesso!". */

import java.util.Scanner;

public class Uni4Comp05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o cupom em formato de texto: ");

        String cupom = teclado.next();

        if (cupom.equals("SOUFURB")) {
            System.out.print("Desconto de 15% aplicado com sucesso!");

        }

        teclado.close();
    }

}
