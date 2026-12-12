package br.edu.conexao;

import java.sql.Connection;		//Representa uma conexÃ£o com o banco.
import java.sql.DriverManager;	//Permite estabelecer conexÃµes JDBC.
import java.sql.SQLException;	//Representa erros relacionados ao acesso ao banco.

public class Conexao {
	
	private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USUARIO = "root";
    private final String SENHA;

    public Conexao() {
        this("");
    }

    public Conexao(String senha) {
        this.SENHA = senha;
    }
    
    public Connection getConexao() throws SQLException {
    	return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
    
    public Connection getConexaoAgenda() throws SQLException {
    	String urlAgenda = URL + "dbAgenda";
    	
    	return DriverManager.getConnection(urlAgenda, USUARIO, SENHA);
    }
    
    public boolean testarConexao() {
    	//Substitui o comando SQL - "SELECT 1;"
        try (Connection conexao = getConexao()) {
            System.out.println("ConexÃ£o com MySQL estabelecida!");
            return true;

        } catch (SQLException e) {
            System.out.println("Falha na conexÃ£o com MySQL!");
            System.out.println("Motivo: " + e.getMessage());
            return false;
        }
    }
    
    public void verificarVersao() {

        try (Connection conexao = getConexao()) {
            String versao = conexao.getMetaData().getDatabaseProductVersion();
            //Substitui o comando SQL - "SELECT VERSION();"
            System.out.println("VersÃ£o do MySQL: " + versao);

        } catch (SQLException e) {
            System.out.println("NÃ£o foi possÃ­vel verificar a versÃ£o do MySQL.");
        }
    }
}
