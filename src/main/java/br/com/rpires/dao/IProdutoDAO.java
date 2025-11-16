package br.com.rpires.dao;

import br.com.rpires.domain.Produto;

public interface IProdutoDAO {
    Produto cadastrar(Produto produto);
    Produto buscarPorId(Long id);
    void excluir(Long id);
    Produto atualizar(Produto produto);
}
