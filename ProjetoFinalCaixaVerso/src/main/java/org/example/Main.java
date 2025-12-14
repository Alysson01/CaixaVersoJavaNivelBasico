package org.example;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("Digite o caminho do diretório: ");
            String caminho = scanner.nextLine();
            Path diretorio = Path.of(caminho);

            if (!Files.exists(diretorio)) {
                System.out.print("Diretório não existe. Deseja criar? (s/n): ");
                String resposta = scanner.nextLine();
                if (resposta.equalsIgnoreCase("s")) {
                    try {
                        Files.createDirectories(diretorio);
                        System.out.println("Diretório criado.");
                    } catch (IOException e) {
                        System.out.println("Erro ao criar diretório.");
                        continue;
                    }
                } else {
                    continue;
                }
            }

            System.out.println("Arquivos do diretório:");
            try (Stream<Path> stream = Files.list(diretorio)) {
                stream.forEach(p -> {
                    try {
                        System.out.println("Nome: " + p.getFileName());
                        System.out.println("Tamanho: " + Files.size(p));
                        System.out.println("Última modificação: " + Files.getLastModifiedTime(p));
                    } catch (IOException e) {
                        System.out.println("Erro ao ler arquivo.");
                    }
                });
            } catch (IOException e) {
                continue;
            }

            while (true) {
                System.out.print("Digite o nome do arquivo (ou 'sair' para outro diretório): ");
                String nomeArquivo = scanner.nextLine();

                if (nomeArquivo.equalsIgnoreCase("sair")) {
                    break;
                }

                Path arquivo = diretorio.resolve(nomeArquivo);

                if (Files.exists(arquivo)) {
                    try {
                        System.out.println("Nome: " + arquivo.getFileName());
                        System.out.println("Tamanho: " + Files.size(arquivo));
                        System.out.println("Última modificação: " + Files.getLastModifiedTime(arquivo));
                    } catch (IOException e) {
                        System.out.println("Erro ao acessar o arquivo.");
                    }
                } else {
                    System.out.println("Arquivo não encontrado.");
                }
            }

            System.out.print("Deseja informar outro diretório? (s/n): ");
            String continuar = scanner.nextLine();
            if (continuar.equalsIgnoreCase("n")) {
                break;
            }
        }

        scanner.close();
    }
}
