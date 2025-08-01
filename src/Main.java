import domain.Pessoa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Pessoa> listaF = new ArrayList<>();
    static List<Pessoa> listaM = new ArrayList<>();

    public static String novo = "S";

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (novo.equalsIgnoreCase("S")) {
            cadastrar();
        }

        System.out.println("****** mulheres *****");
        for (Pessoa pessoa : listaF) {
            System.out.println(pessoa.toString());
        }

        System.out.println("***** homens *****");
        for (Pessoa pessoa : listaM) {
            System.out.println(pessoa.toString());
        }
    }

    public static void cadastrar() {

        System.out.println("Escreva nome e sexo (Ex: Mylena, Feminino" );
        String entrada = scanner.nextLine();
        String[] cadastro = entrada.split(", ");
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(cadastro[0]);
        pessoa.setSexo(cadastro[1]);

        if (pessoa.getSexo().equalsIgnoreCase("feminino")) {
            listaF.add(pessoa);
        } else {
            listaM.add(pessoa);
        }

        System.out.println("Deseja cadastrar mais uma pessoa? (S/N)");
        novo = scanner.nextLine();
    }

}