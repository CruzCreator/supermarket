package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String DB_URL_LOCAL = "jdbc:mysql://mysqlyuri-supermarketcontrol.c.aivencloud.com:14940/supermercado_isa_yuri?sslMode=REQUIRED&serverTimezone=America/Sao_Paulo";
    private static final String DB_DRIVER = "mysqlyuri-supermarketcontrol.c.aivencloud.com";
    private static final String DB_URL = env("DB_URL", DB_URL_LOCAL);
    private static final String DB_USER = env("DB_USER", "avnadmin");
    private static final String DB_PASSWORD = env("DB_PASSWORD", "AVNS_sR6Belp84BbgYHnBPI9");

    // Usa a variavel de ambiente (Render) ou o valor local quando nao existir
    private static String env(String nome, String padrao) {
        String v = System.getenv(nome);
        return (v == null || v.isBlank()) ? padrao : v;
    }
    
    private static ConnectionFactory instance;
    
    private ConnectionFactory(){
        
        try{
            Class.forName(DB_DRIVER);
        }catch(ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado.");
        }
    }
    
    public static ConnectionFactory getInstance(){
        if(instance==null){
            instance = new ConnectionFactory();
            }
        return instance;
        }
    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
    }
    
    public PreparedStatement getPreparedStatement(String sql) throws SQLException{
       Connection con = getConnection();
       return con.prepareStatement(sql, PreparedStatement.NO_GENERATED_KEYS);
    }
}

