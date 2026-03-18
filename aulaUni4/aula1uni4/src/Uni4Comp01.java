/*Uma loja virtual deseja dar um brinde para categorias específicas de clientes. 
Escreva um programa que leia um caractere representando o tipo de cupom ('S' para Especial, 'C' para Comum). 
Se o cupom for igual ('==') a 'S', o programa deve exibir a mensagem:
 "Cupom validado! Você ganhou um adesivo exclusivo." */

import java.util.Scanner;

public class Uni4Comp01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("tipo de cupom: (S/C): ");

        char tipoDeCupom;

        tipoDeCupom = teclado.next().toUpperCase().charAt(0);

        if (tipoDeCupom == 'S') {
            System.out.println("Cupom validado! Você ganhou um adesivo exclusivo.");

        }

        teclado.close();
    }

}
