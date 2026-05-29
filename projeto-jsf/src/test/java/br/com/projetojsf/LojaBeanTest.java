package br.com.projetojsf;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LojaBeanTest {

    private LojaBean loja;


    @BeforeEach
    void configurar() {

        loja = new LojaBean();
        loja.init();
    }


    @Test
    void testeAdicionarAoCarrinho() {

        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarAoCarrinho(livro);
        
        assertEquals(1, loja.getCarrinho().size());
    }


    @Test
    void testeLivroDuplicadoNoCarrinho() {
        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarAoCarrinho(livro);
        loja.adicionarAoCarrinho(livro);

        assertEquals(1, loja.getCarrinho().size());
    }


    @Test
    void testeRemoverDoCarrinho() {

        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarAoCarrinho(livro);
        loja.removerDoCarrinho(livro);
        
        assertTrue(loja.getCarrinho().isEmpty());
    }


    @Test
    void testeTotalCarrinho() {

        LojaBean.Livro livro1 = loja.getLivros().get(0);
        LojaBean.Livro livro2 = loja.getLivros().get(1);
        loja.adicionarAoCarrinho(livro1);
        loja.adicionarAoCarrinho(livro2);
        double totalEsperado =
                livro1.getPreco() + livro2.getPreco();

        assertEquals(totalEsperado, loja.getTotalCarrinho());
    }


    @Test
    void testeCarrinhoVazio() {
        assertEquals(0, loja.getTotalCarrinho());
    }


    @Test
    void testePesquisarLivro() {
        loja.setTermoPesquisa("Harry");
        loja.pesquisar();
        
        assertFalse(loja.getResultadosPesquisa().isEmpty());
    }


    @Test
    void testePesquisaVazia() {
        loja.setTermoPesquisa("");
        loja.pesquisar();
        
        assertTrue(loja.getResultadosPesquisa().isEmpty());
    }


    @Test
    void testeAdicionarWishlist() {
        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarWishlist(livro);

        assertEquals(1, loja.getWishlist().size());
    }


    @Test
    void testeLivroDuplicadoNaWishlist() {
        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarWishlist(livro);
        loja.adicionarWishlist(livro);

        assertEquals(1, loja.getWishlist().size());
    }


    @Test
    void testeMoverParaCarrinho() {

        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarWishlist(livro);
        loja.moverParaCarrinho(livro);
        
        assertTrue(loja.getWishlist().isEmpty());
        assertEquals(1, loja.getCarrinho().size());
    }


    @Test
    void testeMoverParaWishlist() {

        LojaBean.Livro livro = loja.getLivros().get(0);
        loja.adicionarAoCarrinho(livro);
        loja.moverParaWishlist(livro);
        assertTrue(loja.getCarrinho().isEmpty());

        assertEquals(1, loja.getWishlist().size());
    }
}