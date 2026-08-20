package br.com.fiap.view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Exemplo01 {

    static void main(String[] args) {

        try{
            //Registrando o driver do banco de dados
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection conexao = DriverManager.getConnection("jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl", "rm571506", "210504");
            System.out.println("Conectado no banco de dados!");

            //inserir um carro no BD
            Statement stm = conexao.createStatement();
            //Executar um comando SQL no banco de dados
            stm.execute("insert into tb_carro" +
                    "(id, ano, cor, modelo, valor, automatico)" +
                    "VALUES(777456, 2025, 'preto', 'kombosa', 35000.00, 1 )");


            //Fechar a conexão
            conexao.close();
        } catch (ClassNotFoundException e){
            System.out.println("JDBC Not Found"+ e.getMessage());
        } catch (SQLException e){
            System.out.println("Não foi possével conectar no banco de dados"+ e.getMessage());
        }

    }
}
