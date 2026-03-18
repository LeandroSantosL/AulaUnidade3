/* Uma transportadora utiliza uma esteira de separação rápida para pacotes leves, visando agilizar a logística. 
Escreva um algoritmo que leia o peso de uma caixa (em kg). Se o peso for menor ('<') que 2.5 kg, o programa deve informar: 
"Encaminhar para a Esteira Rápida (Pacote Leve)". */

import java.util.Scanner;

public class Uni4Comp03 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Informe o peso da caixa (Kg): ");

        double pesoCaixa = teclado.nextDouble();

        if (pesoCaixa < 2.5) {

            System.out.print("Encaminhar para a Esteira Rápida (Pacote Leve)");
        }

        teclado.close();
    }

}
