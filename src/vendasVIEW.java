import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends javax.swing.JFrame {

    private javax.swing.JTable listaVendas;

    public vendasVIEW() {
        initComponents();
        listarVendas();
    }

    private void initComponents() {
        setTitle("Produtos Vendidos");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.JLabel titulo = new javax.swing.JLabel("Produtos Vendidos", javax.swing.SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Lucida Fax", 0, 18));

        listaVendas = new javax.swing.JTable(new DefaultTableModel(
            new Object[][]{}, new String[]{"ID", "Nome", "Valor", "Status"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        javax.swing.JScrollPane scroll = new javax.swing.JScrollPane(listaVendas);

        javax.swing.JButton btnVoltar = new javax.swing.JButton("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        });

        javax.swing.JPanel rodape = new javax.swing.JPanel();
        rodape.add(btnVoltar);

        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));
        getContentPane().add(titulo, java.awt.BorderLayout.NORTH);
        getContentPane().add(scroll, java.awt.BorderLayout.CENTER);
        getContentPane().add(rodape, java.awt.BorderLayout.SOUTH);

        setSize(540, 400);
        setLocationRelativeTo(null);
    }

    private void listarVendas() {
        try {
            ProdutosDAO produtosdao = new ProdutosDAO();
            DefaultTableModel model = (DefaultTableModel) listaVendas.getModel();
            model.setNumRows(0);

            ArrayList<ProdutosDTO> vendidos = produtosdao.listarProdutosVendidos();
            for (ProdutosDTO p : vendidos) {
                model.addRow(new Object[]{p.getId(), p.getNome(), p.getValor(), p.getStatus()});
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar vendas: " + e.getMessage());
        }
    }
}