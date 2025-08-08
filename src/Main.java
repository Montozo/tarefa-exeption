
import java.util.Scanner;
import java.util.logging.Logger;

public class Main{

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Insira seu nome:");
        String nome = sc.nextLine();
        System.out.println("Insira sua idade:");
        int idade = sc.nextInt();

        try {
            cadastrarUsuario(nome , idade);
        } catch (IdadeInvalidaException e) {
            LOGGER.log(LOGGER.getLevel().WARNING, "USUARIO DEVE SER MAIOR DE IDADE", e);
        } finally {
            System.out.println("Processo de cadastro finalizado");
        }

        sc.close();
    }

    public static void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException{
        if (idade < 18){
            throw new IdadeInvalidaException("Usuario deve ser maior de idade!");
        }
        System.out.println("O Usuario " + nome + " foi cadastrado com sucesso!");
        
    }
}