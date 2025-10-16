package gui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import gui.dao.ClienteDAO;
import gui.dao.IClienteDAO;
import gui.domain.Cliente;

public class ClienteTest {
	
	@Test
	public void cadastrarTest() throws Exception {
		IClienteDAO dao = new ClienteDAO();
		
		Cliente cliente = new Cliente();
		cliente.setCodigo("02");
		cliente.setNome("Thay Batista");
		
		Integer qtd = dao.cadastrar(cliente);
		
		assertTrue(qtd == 1);
		
		Cliente clienteBD = dao.consultar(cliente.getCodigo());
		assertNotNull(clienteBD);
		assertNotNull(clienteBD.getId());
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());
		
		Integer qtdDel = dao.deletar(clienteBD);
		assertNotNull(qtdDel);
	}
	
	@Test
	public void buscarTest() throws Exception {
		IClienteDAO dao = new ClienteDAO();
		Cliente cliente = new Cliente();
		
		cliente.setCodigo("01");
		cliente.setNome("Gui Oliveira");
		
		Integer qtd = dao.cadastrar(cliente);
		assertTrue(qtd == 1);
		
		Cliente clienteBd = dao.consultar(cliente.getCodigo());
		assertEquals(cliente.getCodigo(), clienteBd.getCodigo());
		
		Integer qtdDel = dao.deletar(clienteBd);
		assertNotNull(qtdDel);
	}
	
	@Test
	public void buscarTodosTest() throws Exception {
	    IClienteDAO dao = new ClienteDAO();

	    Cliente cliente1 = new Cliente();
	    cliente1.setCodigo("03");
	    cliente1.setNome("Teste");

	    Cliente cliente2 = new Cliente();
	    cliente2.setCodigo("04");
	    cliente2.setNome("Teste2");

	    dao.cadastrar(cliente1);
	    dao.cadastrar(cliente2);

	    List<Cliente> listBD = dao.buscarTodos();
	    assertNotNull(listBD);
	    assertTrue(listBD.size() >= 2);

	    boolean encontrouCliente1 = listBD.stream()
	        .anyMatch(c -> c.getCodigo().equals("03") && c.getNome().equals("Teste"));
	    boolean encontrouCliente2 = listBD.stream()
	        .anyMatch(c -> c.getCodigo().equals("04") && c.getNome().equals("Teste2"));

	    assertTrue(encontrouCliente1);
	    assertTrue(encontrouCliente2);

	    dao.deletar(cliente1);
	    dao.deletar(cliente2);
	}
}
