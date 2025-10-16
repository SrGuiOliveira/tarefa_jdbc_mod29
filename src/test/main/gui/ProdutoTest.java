package gui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import gui.domain.Produto;
import gui.dao.IProdutoDAO;
import gui.dao.ProdutoDAO;


public class ProdutoTest {
	@Test
	public void cadastrarTest() throws Exception {
		IProdutoDAO dao = new ProdutoDAO();
		
		Produto produto = new Produto();
		produto.setCodigo("02");
		produto.setNome("PS5 Slim");
		
		Integer qtd = dao.cadastrar(produto);
		
		assertTrue(qtd == 1);
		
		Produto produtoBD = dao.consultar(produto.getCodigo());
		assertNotNull(produtoBD);
		assertNotNull(produtoBD.getId());
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		assertEquals(produto.getNome(), produtoBD.getNome());
		
		Integer qtdDel = dao.deletar(produtoBD);
		assertNotNull(qtdDel);
	}
	
	@Test
	public void buscarTest() throws Exception {
		IProdutoDAO dao = new ProdutoDAO();
		Produto produto = new Produto();
		
		produto.setCodigo("01");
		produto.setNome("TV Oled 4k 55");
		
		Integer qtd = dao.cadastrar(produto);
		assertTrue(qtd == 1);
		
		Produto produtoBD = dao.consultar(produto.getCodigo());
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		
		Integer qtdDel = dao.deletar(produtoBD);
		assertNotNull(qtdDel);
	}
	
	@Test
	public void buscarTodosTest() throws Exception {
		IProdutoDAO dao = new ProdutoDAO();

		Produto produto1 = new Produto();
		produto1.setCodigo("05");
		produto1.setNome("Teste");

		Produto produto2 = new Produto();
		produto2.setCodigo("06");
		produto2.setNome("Teste2");

	    dao.cadastrar(produto1);
	    dao.cadastrar(produto2);

	    List<Produto> listBD = dao.buscarTodos();
	    assertNotNull(listBD);
	    assertTrue(listBD.size() >= 2);

	    boolean encontrouProduto1 = listBD.stream()
	        .anyMatch(c -> c.getCodigo().equals("05") && c.getNome().equals("Teste"));
	    boolean encontrouProduto2 = listBD.stream()
	        .anyMatch(c -> c.getCodigo().equals("06") && c.getNome().equals("Teste2"));

	    assertTrue(encontrouProduto1);
	    assertTrue(encontrouProduto2);

	    dao.deletar(produto1);
	    dao.deletar(produto2);
	}
}
