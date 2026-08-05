package br.com.fiap.view;

import java.util.HashSet;
import java.util.Set;

public class Exemplo02 {
    static void main() {

        String nomeTurma = "1TDSPV";

        Set<Integer> rmAlunos = new HashSet<>();

        rmAlunos.add(571506);

        System.out.println("O RM e"+ rmAlunos.size());
    }
}
