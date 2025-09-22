package Exemplo;

import Exemplo.dao.dao;
import Exemplo.Model.X;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private static final Scanner sc = new Scanner(System.in);
    private static final dao dao = new dao();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1) Listar");
            System.out.println("2) Inserir");
            System.out.println("3) Excluir");
            System.out.println("4) Atualizar");
            System.out.println("5) Sair");
            System.out.print("Escolha: ");
            String opt = sc.nextLine().trim();

            try {
                switch (opt) {
                    case "1": listar(); break;
                    case "2": inserir(); break;
                    case "3": excluir(); break;
                    case "4": atualizar(); break;
                    case "5": System.out.println("Saindo..."); return;
                    default: System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                e.printStackTrace(System.out);
            }
        }
    }

    private static void listar() throws Exception {
        List<X> lista = dao.listAll();
        System.out.println("\n--- Lista de X ---");
        if (lista.isEmpty()) {
            System.out.println("(vazio)");
            return;
        }
        for (X x : lista) {
            System.out.println(x);
        }
    }

    private static void inserir() throws Exception {
        X x = new X();
        System.out.print("Nome: ");
        x.setNome(sc.nextLine());
        System.out.print("Descrição: ");
        x.setDescricao(sc.nextLine());
        int id = dao.insert(x);
        System.out.println("Inserido com id = " + id);
    }

    private static void excluir() throws Exception {
        System.out.print("Id para excluir: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean ok = dao.delete(id);
        System.out.println(ok ? "Registro excluído." : "Registro não encontrado.");
    }

    private static void atualizar() throws Exception {
        System.out.print("Id para atualizar: ");
        int id = Integer.parseInt(sc.nextLine());
        X x = dao.findById(id);
        if (x == null) {
            System.out.println("Registro não encontrado.");
            return;
        }
        System.out.println("Atualizando: " + x);
        System.out.print("Novo nome (enter = mantem): ");
        String nome = sc.nextLine();
        if (!nome.trim().isEmpty()) x.setNome(nome);
        System.out.print("Nova descrição (enter = mantem): ");
        String desc = sc.nextLine();
        if (!desc.trim().isEmpty()) x.setDescricao(desc);
        boolean ok = dao.update(x);
        System.out.println(ok ? "Atualizado com sucesso." : "Falha ao atualizar.");
    }
}
