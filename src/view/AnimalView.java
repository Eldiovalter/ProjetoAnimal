package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AnimalView extends JFrame {
    private JTextField txtNome;
    private JTextField txtIdade;
    private JComboBox<String> comboTipo;
    private JButton btnAdicionar;
    private JButton btnListar;
    private JButton btnSom;
    private JTable table;
    private DefaultTableModel tableModel;

    public AnimalView() {
        setTitle("Cadastro de Animais");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,4,4,4);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblNome = new JLabel("Nome:");
        gbc.gridx = 0; gbc.gridy = 0;
        painelForm.add(lblNome, gbc);

        txtNome = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 0;
        painelForm.add(txtNome, gbc);

        JLabel lblIdade = new JLabel("Idade:");
        gbc.gridx = 0; gbc.gridy = 1;
        painelForm.add(lblIdade, gbc);

        txtIdade = new JTextField(5);
        gbc.gridx = 1; gbc.gridy = 1;
        painelForm.add(txtIdade, gbc);

        JLabel lblTipo = new JLabel("Tipo:");
        gbc.gridx = 0; gbc.gridy = 2;
        painelForm.add(lblTipo, gbc);

        comboTipo = new JComboBox<>(new String[] {"Cachorro", "Gato"});
        gbc.gridx = 1; gbc.gridy = 2;
        painelForm.add(comboTipo, gbc);

        btnAdicionar = new JButton("Adicionar");
        btnListar = new JButton("Recarregar");
        btnSom = new JButton("Imprimir Sons (recursivo)");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnSom);

        // Tabela
        tableModel = new DefaultTableModel(new Object[] {"Tipo", "Nome", "Idade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);

        // Layout principal
        Container c = getContentPane();
        c.setLayout(new BorderLayout());
        c.add(painelForm, BorderLayout.NORTH);
        c.add(painelBotoes, BorderLayout.CENTER);
        c.add(scroll, BorderLayout.SOUTH);
    }

    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextField getTxtIdade() {
        return txtIdade;
    }

    public JComboBox<String> getComboTipo() {
        return comboTipo;
    }

    public JButton getBtnAdicionar() {
        return btnAdicionar;
    }

    public JButton getBtnListar() {
        return btnListar;
    }

    public JButton getBtnSom() {
        return btnSom;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}