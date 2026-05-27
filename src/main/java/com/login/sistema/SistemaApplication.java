package com.login.sistema;

import com.login.sistema.Conexao.Conexao;
import com.login.sistema.bancoDeDados.login;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.util.Scanner;

@SpringBootApplication
public class SistemaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaApplication.class, args);
		Scanner leitura = new Scanner(System.in);
		Conexao connect = new Conexao();
		login l = new login();

		System.out.println("Oque você deseja fazer?");
		System.out.println("1 - Cadastrar uma conta");
		System.out.println("2 - Entrar em uma conta");
		var escolha = leitura.nextInt();

		switch (escolha) {
			case 1:
				l.cadastrar();
				break;
			case 2:
				l.entrarEmConta();
				break;
			default:
				System.out.println("opção invalida!");
		}
	}
}
