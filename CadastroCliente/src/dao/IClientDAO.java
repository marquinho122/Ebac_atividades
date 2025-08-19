package dao;

import java.util.Collection;

import domain.Client;

public interface IClientDAO {

	public Boolean register(Client client);
	
	public void delete(Long cpf);
	
	public void toggle(Client client);
	
	public Client consult(Long cpf);
	
	public Collection<Client> searchAll();
}
