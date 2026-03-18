/* Um portal de jogos educativos possui uma área de chat restrita para adolescentes. 
Para acessar, o usuário deve ter uma idade mínima.
Escreva um programa que leia a idade do usuário e, 
caso ela seja maior ou igual ('>=') a 13 anos, 
exiba a mensagem: "Acesso ao chat liberado!". */

import java.util.Scanner;

public class Uni4Comp04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.print("Iforme a sua idade: ");

        int idade = teclado.nextInt();

        if (idade >= 13) {

            System.out.print("Acesso ao chat liberado!");
        }

        teclado.close();

    }

}
