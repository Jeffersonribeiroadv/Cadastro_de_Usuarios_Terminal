import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {
        List<Usuarios> usuariosList = new ArrayList<>();
        String resultadodabusca = "";
        int sair = 0;
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

       while(sair == 0){
           System.out.println("***MENU***");
           System.out.println(" 1 - Cadastrar usuario \n ");
           System.out.println(" 2 - Listar usuarios \n");
           System.out.println(" 3 - Buscar usuarios \n");
           System.out.println(" 4 - Sair \n");
           opcao = leia.nextInt();
           leia.nextLine();
            switch (opcao){
                case 1:
                    System.out.println("Quantos usuarios você deseja cadastrar? \n");
                    int qtdusuarios = leia.nextInt();
                    leia.nextLine();
                    for(int i = 0; i < qtdusuarios; i++){
                       System.out.println("Digite o nome do usuario: \n");
                       String nomeDoUsuario = leia.nextLine();
                        System.out.println("Digite a idade do usuario: \n");
                        int idadeDoUsuario = leia.nextInt();
                        leia.nextLine();

                        Usuarios usuario = new Usuarios(nomeDoUsuario, idadeDoUsuario);

                        usuariosList.add(usuario);
                    }
                    break;
                case 2 :
                    System.out.print("Lista de Usuario\n");
                  for(Usuarios usuario : usuariosList){
                      System.out.println(usuario.usuariocadxastrado());
                  }                    break;


                case 3 :
                   String busca = leia.nextLine();
                    for(Usuarios usuario : usuariosList) {
                        if(usuario.getName().equals(busca)){
                            resultadodabusca = usuario.usuariocadxastrado();
                            break;
                           }
                        }
                    if (resultadodabusca.isEmpty()){
                        System.out.println("Usuário não Encontrado! \n");
                    }
                    System.out.println(resultadodabusca);
                    break;

                case 4 :
                    sair = 4;
                    break;
            }

    }
}}