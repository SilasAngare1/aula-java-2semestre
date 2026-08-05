package br.com.fiap.view;

import br.com.fiap.model.Veiculo;

import java.util.ArrayList;
import java.util.List;

public class Exemplo04 {

    static void main() {
        //criar uma lista de veiculos
        List <Veiculo> listaVeiculos= new ArrayList<>();
        //criar 3 veiculos
        Veiculo veiculo1 = new Veiculo("SILAS123",2023,"135i");
        Veiculo veiculo2 = new Veiculo("456SILAS",2021,"UP");
        Veiculo veiculo3 = new Veiculo("321silas",2022,"SONIC");


        //adcionar os 3 veiculos na lista

        listaVeiculos.add(veiculo1);
        listaVeiculos.add(veiculo2);
        listaVeiculos.add(veiculo3);

    }
}
