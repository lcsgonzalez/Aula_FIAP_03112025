import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ArrayList<CD> listaCD = new ArrayList<>();
        String opcao="";
        boolean encontrado=false;
        int idCD;
        String nomeCD;
        String enderecoCD;
        int idGerente;
        String nomeGerente;

        while(!opcao.equals("0")) {
            System.out.println("Bem-vindo ao sistema da XPTO alimentos");
            System.out.println("1. Cadastrar CD");
            System.out.println("2. Atualizar CD");
            System.out.println("3. Imprimir CD");
            System.out.println("4. Excluir CD");
            System.out.println("0. Sair");

            opcao = Leitura.entDados("Digite a opção desejada: ");

            switch (opcao) {
                case "1":
                    idCD = Integer.parseInt(Leitura.entDados("Digite o id do CD: "));
                    nomeCD = Leitura.entDados("Digite o nome do CD:");
                    enderecoCD = Leitura.entDados("Digite o endereço do CD:");
                    idGerente = Integer.parseInt(Leitura.entDados("Digite o id do gerente:"));
                    nomeGerente = Leitura.entDados("Digite o nome do gerente:");
                    Gerente gCadastrar = new Gerente(idGerente, nomeGerente);
                    CD cdCadastrar = new CD(idCD, nomeCD, enderecoCD, gCadastrar);
                    listaCD.add(cdCadastrar);
                    break;
                case "2":
                    encontrado = false;
                    int idAtualizar = Integer.parseInt(Leitura.entDados("Digite o id que deseja atualizar: "));
                    for(int i=0; i<listaCD.size(); i++){
                        if(listaCD.get(i).getId() == idAtualizar){
                            listaCD.get(i).setNome(Leitura.entDados("Digite o nome do CD:"));
                            listaCD.get(i).setEndereco(Leitura.entDados("Digite o endereço do CD:"));
                            listaCD.get(i).getGerente().setId(Integer.parseInt(Leitura.entDados("Digite o id do gerente:")));
                            listaCD.get(i).getGerente().setNome(Leitura.entDados("Digite o nome do gerente:"));
                            System.out.printf("CD %d atualizado com sucesso\n",idAtualizar);
                            encontrado=true;
                            break;
                        }
                    }
                    if(!encontrado)
                        System.out.println("id digitado não existe");
                    break;
                case "3":
                    for (CD c : listaCD) {
                        System.out.println(c.toString());
                    }
                    break;
                case "4":
                    encontrado = false;
                    int idExcluir = Integer.parseInt(Leitura.entDados("Digite o id que deseja excluir: "));
                    for(int i=0; i<listaCD.size(); i++){
                        if(listaCD.get(i).getId() == idExcluir){
                            listaCD.remove(i);
                            System.out.printf("CD %d excluído com sucesso\n",idExcluir);
                            encontrado=true;
                            break;
                        }
                    }
                    if(!encontrado)
                        System.out.println("id digitado não existe");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        Leitura.encerrar();
    }
}