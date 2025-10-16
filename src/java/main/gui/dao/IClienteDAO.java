package gui.dao;

import java.util.List;

import gui.domain.Cliente;

public interface IClienteDAO {
	
	public Integer cadastrar(Cliente cliente) throws Exception;

	public Cliente consultar(String codigo) throws Exception;

	public Integer deletar(Cliente clienteBD) throws Exception;

	public List<Cliente> buscarTodos() throws Exception;
}
