package br.com.fiap.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Exemplo03 {

    static void main() {
        //criar lista alunos
        List<String> listaAlunos = new ArrayList<>();

        //adcionar 2 nomes
        listaAlunos.add("Silas");
        listaAlunos.add("nikola");

        //verificar se existe nomes na lista
        if (listaAlunos.isEmpty())
            System.out.println("A lista vazia");
        else
            System.out.println("A lista contem nomes");

        if (listaAlunos.contains("nikola") == true)
            System.out.println("tem nikola");
        else
            System.out.println("nao tem nikola");

        //Exibir a quantidade
        System.out.println("A quantidade de alunos é "+ listaAlunos.size());


        System.out.println(listaAlunos.subList(0,1));

        System.out.println(listaAlunos.subList(0,2));


    }
}
