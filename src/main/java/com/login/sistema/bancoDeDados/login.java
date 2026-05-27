package com.login.sistema.bancoDeDados;

import com.login.sistema.Conexao.Conexao;

import javax.management.Query;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class login {
    Scanner sc = new Scanner(System.in);
    Conexao banco = new Conexao();

    public void cadastrar() {
        System.out.println("Digite seu nome de usuario: ");
        String nome = sc.nextLine();

        System.out.println("Digite seu email: ");
        String email = sc.nextLine();

        String sqlVerificar = "select * from usuario where email = ?";
        try {
            PreparedStatement verificar = banco.getConexao().prepareStatement(sqlVerificar);
            verificar.setString(1, email);
            ResultSet jaTem = verificar.executeQuery();

            if (jaTem.next()) {
                System.out.println("Este email já existe");
                cadastrar();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Digite uma senha: ");
        String senha = sc.next();

        System.out.println("Confirme sua senha: ");
        String confirmaSenha = sc.next();

        while (!senha.equals(confirmaSenha)) {
            System.out.println("Senha diferente da primeira digitada");
            confirmaSenha = sc.next();
        }

        String sql = "insert into usuario (nome, email, senha) values (?, ?, ?)";

        try {
            PreparedStatement stm = banco.getConexao().prepareStatement(sql);
            stm.setString(1, nome);
            stm.setString(2, email);
            stm.setString(3, senha);
            stm.executeUpdate();
            System.out.println("usuario cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    public void entrarEmConta() {
        String sql = "select * from usuario where email = ? and senha = ?";

        System.out.println("Digite seu email: ");
        String email = sc.nextLine();

        System.out.println("Digite sua senha: ");
        String senha = sc.nextLine();

        try {
            PreparedStatement stm = banco.getConexao().prepareStatement(sql);
            stm.setString(1, email);
            stm.setString(2, senha);
            ResultSet result = stm.executeQuery();

            if (result.next()) {
                System.out.println("Login feito com sucesso!");
            } else {
                System.out.println("Email não existe ou Senha incorreta");
                System.out.println("Tentar de novo? [S/N]");
                String tentarDenovo = sc.nextLine();

                if (tentarDenovo.equalsIgnoreCase("S")) {
                    entrarEmConta();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}




