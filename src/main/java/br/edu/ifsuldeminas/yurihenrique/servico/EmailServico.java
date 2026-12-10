package br.edu.ifsuldeminas.yurihenrique.servico;

public class EmailServico {

    public static boolean enviarEmailRecuperacao(String destinatario, String linkRecuperacao) {
        System.out.println("==================================================");
        System.out.println("[RECUPERAÇÃO DE SENHA - SUPERMERCADO]");
        System.out.println("Para: " + destinatario);
        System.out.println("Link de Redefinição: " + linkRecuperacao);
        System.out.println("Validade: 30 minutos");
        System.out.println("==================================================");
        return true;
    }
}
