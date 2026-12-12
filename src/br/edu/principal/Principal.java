package br.edu.principal;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.visao.ContatoView;

public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Principal::iniciar);
    }

    private static void iniciar() {

        JPasswordField campo = new JPasswordField();

        int opcao = JOptionPane.showConfirmDialog(
            null,
            campo,
            "Informe a senha do MySQL",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (opcao != JOptionPane.OK_OPTION) {
            return;
        }

        Conexao conexao = new Conexao(
            new String(campo.getPassword())
        );

        InicializadorBanco inicializador =
            new InicializadorBanco(conexao);

        try {

            try (Connection teste = conexao.getConexao()) {
                System.out.println("MySQL conectado.");
            }

            conexao.verificarVersao();

            if (!inicializador.bancoExiste()) {

                boolean autorizar =
                    JOptionPane.showConfirmDialog(
                        null,
                        "Criar o banco dbAgenda?",
                        "Inicializacao",
                        JOptionPane.YES_NO_OPTION
                    ) == JOptionPane.YES_OPTION;

                if (!inicializador.prepararBanco(autorizar)) {
                    return;
                }
            }

            if (!inicializador.tabelaExiste()) {

                boolean autorizar =
                    JOptionPane.showConfirmDialog(
                        null,
                        "Criar a tabela tbContato?",
                        "Inicializacao",
                        JOptionPane.YES_NO_OPTION
                    ) == JOptionPane.YES_OPTION;

                if (!inicializador.prepararTabela(autorizar)) {
                    return;
                }
            }

            ContatoDAO dao = new ContatoDAO(conexao);

            AgendaController controller =
                new AgendaController(dao);

            JFrame tela = new JFrame(
                "KeyPasso - Agenda de Contatos"
            );

            tela.setContentPane(new ContatoView(controller));
            tela.setSize(1150, 720);
            tela.setMinimumSize(
                new java.awt.Dimension(950, 600)
            );

            tela.setLocationRelativeTo(null);
            tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            tela.setVisible(true);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                null,
                e.getMessage(),
                "Erro de conexao",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}