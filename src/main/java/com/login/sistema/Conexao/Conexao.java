package com.login.sistema.Conexao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {
    Connection conexao;

    public Connection getConexao() {
        return conexao;
    }

    {
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader()
                    .getResourceAsStream("application.properties");
            props.load(input);

            conexao = DriverManager.getConnection(
                    props.getProperty("spring.datasource.url"),
                    props.getProperty("spring.datasource.username"),
                    props.getProperty("spring.datasource.password")
            );

            if (conexao != null) {
                System.out.println("Conexão feita com sucesso");
            } else {
                System.out.println("Não foi conectado");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}