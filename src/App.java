import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
public class App extends JFrame {
    private final FornecedorDAO dao = new FornecedorDAO();
    private final DefaultListModel<String> modeloLista = new DefaultListModel<>();
    private final JList<String> lista = new JList<>(modeloLista);
    private List<Fornecedor> registros;
    public App() {
        setTitle("Gerenciador de Loja de Roupa");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new javax.swing.JLabel("GERENCIAMENTO DE LOJA DE ROUPA", javax.swing.SwingConstants.CENTER), "North");
        lista.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(lista), "Center");
        JPanel painelBotoes = new JPanel();
        JButton botaoAdicionar = new JButton("Adicionar");
        JButton botaoEditar = new JButton("Editar");
        JButton botaoRemover = new JButton("Remover");
        JButton botaoAtualizar = new JButton("Atualizar lista");
        painelBotoes.add(botaoAdicionar);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoRemover);
        painelBotoes.add(botaoAtualizar);
        add(painelBotoes, "South");
        botaoAdicionar.addActionListener(e -> adicionarRegistro());
        botaoEditar.addActionListener(e -> editarRegistro());
        botaoRemover.addActionListener(e -> removerRegistro());
        botaoAtualizar.addActionListener(e -> atualizarLista());
        atualizarLista();
    }
    private void atualizarLista() {
        modeloLista.clear();
        try {
            registros = dao.listar();
            for (Fornecedor item : registros) {
                modeloLista.addElement("ID: " + item.getId() + " | " + item.getRazaoSocial());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível carregar os registros: " + e.getMessage());
        }
    }
    private void adicionarRegistro() {
        try {
            Fornecedor novo = lerDados(0, null);
            if (novo == null) return;
            dao.cadastrar(novo);
            JOptionPane.showMessageDialog(this, "Fornecedor cadastrado.");
            atualizarLista();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Confira os campos numéricos e informe valores válidos.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar o fornecedor. " + e.getMessage());
        }
    }
    private void editarRegistro() {
        int indice = lista.getSelectedIndex();
        if (indice < 0) { JOptionPane.showMessageDialog(this, "Selecione um registro para editar."); return; }
        try {
            Fornecedor atual = registros.get(indice);
            Fornecedor alterado = lerDados(atual.getId(), atual);
            if (alterado == null) return;
            dao.atualizar(alterado);
            JOptionPane.showMessageDialog(this, "Dados do fornecedor alterados.");
            atualizarLista();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Confira os campos numéricos e informe valores válidos.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar o fornecedor. " + e.getMessage());
        }
    }
    private void removerRegistro() {
        int indice = lista.getSelectedIndex();
        if (indice < 0) { JOptionPane.showMessageDialog(this, "Selecione um registro para remover."); return; }
        Fornecedor selecionado = registros.get(indice);
        int confirmacao = JOptionPane.showConfirmDialog(this, "Remover o registro ID " + selecionado.getId() + "?", "Confirmar remoção", JOptionPane.YES_NO_OPTION);
        if (confirmacao != JOptionPane.YES_OPTION) return;
        try {
            dao.excluir(selecionado.getId());
            JOptionPane.showMessageDialog(this, "Fornecedor removido.");
            atualizarLista();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao remover e fornecedor. " + e.getMessage());
        }
    }
    private Fornecedor lerDados(int id, Fornecedor atual) {
        JTextField campo_razaoSocial = new JTextField(atual == null ? "" : String.valueOf(atual.getRazaoSocial()), 18);
        JTextField campo_cnpj = new JTextField(atual == null ? "" : String.valueOf(atual.getCnpj()), 18);
        JTextField campo_telefone = new JTextField(atual == null ? "" : String.valueOf(atual.getTelefone()), 18);
        JTextField campo_cidade = new JTextField(atual == null ? "" : String.valueOf(atual.getCidade()), 18);
        JTextField campo_prazoEntregaDias = new JTextField(atual == null ? "" : String.valueOf(atual.getPrazoEntregaDias()), 18);
        JTextField campo_valorMedioCompra = new JTextField(atual == null ? "" : String.valueOf(atual.getValorMedioCompra()), 18);
        JTextField campo_dataCadastro = new JTextField(atual == null ? "" : String.valueOf(atual.getDataCadastro()), 18);
        Object[] campos = {
            "Razão Social (Nome da empresa):", campo_razaoSocial,
            "CNPJ:", campo_cnpj,
            "Telefone:", campo_telefone,
            "Cidade:", campo_cidade,
            "Prazo de entrega (dias):", campo_prazoEntregaDias,
            "Valor média por compra:", campo_valorMedioCompra,
            "Data do Cadastro:", campo_dataCadastro
        };
        int opcao = JOptionPane.showOptionDialog(this, campos, id == 0 ? "Adicionar registro" : "Editar registro", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[] {"Salvar", "Cancelar"}, "Salvar");
        if (opcao != 0) return null;
        String texto_razaoSocial = campo_razaoSocial.getText().trim();
        String texto_cnpj = campo_cnpj.getText().trim();
        String texto_telefone = campo_telefone.getText().trim();
        String texto_cidade = campo_cidade.getText().trim();
        String texto_prazoEntregaDias = campo_prazoEntregaDias.getText().trim();
        String texto_valorMedioCompra = campo_valorMedioCompra.getText().trim();
        String texto_dataCadastro = campo_dataCadastro.getText().trim();
        if (texto_razaoSocial.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (texto_cnpj.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (texto_telefone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (texto_cidade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (texto_prazoEntregaDias.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try { if (Integer.parseInt(texto_prazoEntregaDias) < 0) throw new NumberFormatException(); }
        catch (NumberFormatException e) { JOptionPane.showMessageDialog(this, "Revise os valores numéricos.", "Valor inválido", JOptionPane.ERROR_MESSAGE); return null; }
        if (texto_valorMedioCompra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try { double valor_valorMedioCompra = Double.parseDouble(texto_valorMedioCompra.replace(',', '.')); if (!Double.isFinite(valor_valorMedioCompra) || valor_valorMedioCompra < 0) throw new NumberFormatException(); }
        catch (NumberFormatException e) { JOptionPane.showMessageDialog(this, "Revise os valores numéricos.", "Valor inválido", JOptionPane.ERROR_MESSAGE); return null; }
        if (texto_dataCadastro.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Dados obrigatórios", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try { Date.valueOf(texto_dataCadastro); }
        catch (IllegalArgumentException e) { JOptionPane.showMessageDialog(this, "Use a data AAAA-MM-DD.", "Data inválida", JOptionPane.ERROR_MESSAGE); return null; }
        return new Fornecedor(id, texto_razaoSocial, texto_cnpj, texto_telefone, texto_cidade, Integer.parseInt(texto_prazoEntregaDias), Double.parseDouble(texto_valorMedioCompra.replace(',', '.')), Date.valueOf(texto_dataCadastro));
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
