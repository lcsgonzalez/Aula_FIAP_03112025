import java.util.Scanner;

public class Leitura {
    private static Scanner s = new Scanner(System.in);

    public static String entDados(String msg){
        System.out.println(msg);
        String dado = s.nextLine();
        return dado;
    }

    public static void encerrar(){
        s.close();
    }

}
