package br.com.rpires;

import br.com.rpires.dao.IProdutoDAO;
import br.com.rpires.dao.ProdutoDAO;
import br.com.rpires.domain.Produto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProdutoTest {

    private IProdutoDAO produtoDAO = new ProdutoDAO();

    @Test
    public void deveCadastrarProduto() {
        Produto produto = new Produto("Caderno", 15.90, 50);
        produto = produtoDAO.cadastrar(produto);

        assertNotNull(produto);
        assertNotNull(produto.getId());
    }
}
