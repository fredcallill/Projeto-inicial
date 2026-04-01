import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class listagemVIEW extends JFrame {
    private JTable tabela;
    private JScrollPane scroll;
    private JButton btnVender;
    private JButton btnConsultarVendas;

    public listagemVIEW() {
        setTitle("Lista de Produtos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tabela = new JTable();
        scroll = new JScrollPane(tabela);

        btnVender = new JButton("Vender Produto");
        btnConsultarVendas = new JButton("Consultar Vendas");

        carregarProdutos();

       
        JPanel panel = new JPanel();
        panel.add(btnVender);
        panel.add(btnConsultarVendas);

        add(scroll, "Center");
        add(panel, "South");

        
        btnVender.addActionListener(e -> {
            int selectedRow = tabela.getSelectedRow();
            if (selectedRow != -1) {
                int id = (int) tabela.getValueAt(selectedRow, 0); 
                ProdutosDAO dao = new ProdutosDAO();
                dao.venderProduto(id);
                JOptionPane.showMessageDialog(this, "Produto vendido com sucesso!");
                carregarProdutos(); 
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um produto para vender.");
            }
        });

        
        btnConsultarVendas.addActionListener(e -> {
            vendasVIEW vendas = new vendasVIEW();
            vendas.setVisible(true);
        });
    }

    private void carregarProdutos() {
        ProdutosDAO dao = new ProdutosDAO();
        ArrayList<ProdutosDTO> lista = dao.listarProdutos();

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
        );

        for (ProdutosDTO p : lista) {
            model.addRow(new Object[]{p.getId(), p.getNome(), p.getValor(), p.getStatus()});
        }

        tabela.setModel(model);
    }
}
