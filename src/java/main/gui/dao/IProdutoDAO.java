package gui.dao;

import java.util.List;

import gui.domain.Produto;


public interface IProdutoDAO {
	public Integer cadastrar(Produto produto) throws Exception;

	public Produto consultar(String codigo) throws Exception;

	public Integer deletar(Produto produto) throws Exception;

	public List<Produto> buscarTodos() throws Exception;
}
