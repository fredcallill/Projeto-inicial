import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class vendasVIEW extends JFrame {
    private JTable tabela;
    private JScrollPane scroll;

    public vendasVIEW() {
        setTitle("Produtos Vendidos");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tabela = new JTable();
        scroll = new JScrollPane(tabela);
        add(scroll);

        carregarProdutosVendidos();
    }

    private void carregarProdutosVendidos() {
        ProdutosDAO dao = new ProdutosDAO();
        ArrayList<ProdutosDTO> lista = dao.listarProdutosVendidos();

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
        );

        for (ProdutosDTO p : lista) {
            model.addRow(new Object[]{p.getId(), p.getNome(), p.getValor(), p.getStatus()});
        }

        tabela.setModel(model);
    }
}
