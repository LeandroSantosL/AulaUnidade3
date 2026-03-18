/* Um sistema de monitoramento de TI verifica o status de um servidor através de códigos numéricos. 
O código 1 significa que o sistema está "OK". Escreva um algoritmo que leia um número inteiro representando o status atual. 
Se o status for diferente ('!=') de 1, o programa deve exibir o alerta: "ATENÇÃO: Sistema operando com instabilidade!" */

import java.util.Scanner;

public class Uni4Comp02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Status: ");

        int status = teclado.nextInt();

        if (status != 1) {
            System.out.print("ATENÇÃO: Sistema operando com instabilidade!");
        }

        teclado.close();

    }

}
