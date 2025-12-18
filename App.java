import java.util.Scanner;
public class App {
    /**
     * @param args
     */
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
     System.out.print("digite a nota do seu primeiro bimestre ");
            double nota1;
       
       
            do {
                nota1 = sc.nextDouble();

           if (nota1 < 0 || nota1 > 10) {
        System.out.println("Nota invalida, tente novamente.");
    }

        } while (nota1 < 0 || nota1 > 10);


        System.out.print("digite a nota do seu segundo bimestre ");
            double nota2;
                  do {
                nota2 = sc.nextDouble();

           if (nota2 < 0 || nota2 > 10) {
        System.out.println("Nota invalida, tente novamente.");
    }

        } while (nota2 < 0 || nota2 > 10);

        System.out.print("digite a nota do seu terceiro bimestre ");
            double nota3;

         do {
            nota3 = sc.nextDouble();

            if (nota3 < 0 || nota3 > 10) {
                System.out.println("Nota invalida, tente novamente.");
    }

        } while (nota3 < 0 || nota3 > 10);

        System.out.print("digite a nota do seu quarto bimestre ");
            double nota4;
                 do {
                nota4 = sc.nextDouble();

           if (nota4 < 0 || nota4 > 10) {
        System.out.println("Nota invalida, tente novamente.");
    }

        } while (nota4 < 0 || nota4 > 10);

        double soma = nota1 + nota2 + nota3 + nota4;
        
        double media = soma / 4;

        if (media >= 6) {
            System.out.println("voce esta aprovado");
            
        }
        else if (media >= 5){

            System.out.println("voce esta de recuperacao");
            }

        else {
            System.out.println("voce esta reprovado");
        }
        

    sc.close();
    
    }
    }