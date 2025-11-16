package br.com.rpires.dao;

import br.com.rpires.domain.Produto;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ProdutoDAO implements IProdutoDAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    public ProdutoDAO() {
        emf = Persistence.createEntityManagerFactory("ExemploJPA");
        em = emf.createEntityManager();
    }

    @Override
    public Produto cadastrar(Produto produto) {
        em.getTransaction().begin();
        em.persist(produto);
        em.getTransaction().commit();
        return produto;
    }

    @Override
    public Produto buscarPorId(Long id) {
        return em.find(Produto.class, id);
    }

    @Override
    public void excluir(Long id) {
        Produto produto = em.find(Produto.class, id);
        if (produto != null) {
            em.getTransaction().begin();
            em.remove(produto);
            em.getTransaction().commit();
        }
    }

    @Override
    public Produto atualizar(Produto produto) {
        em.getTransaction().begin();
        produto = em.merge(produto);
        em.getTransaction().commit();
        return produto;
    }
}
