package dao;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import domain.Client;

public class ClientMapDAO implements IClientDAO {
	
	private Map<Long, Client> map = new HashMap<>();
	
	public ClientMapDAO() {
	}

	public Map<Long, Client> getMap() {
		return map;
	}

	@Override
	public Boolean register(Client client) {
		if(map.containsKey(client.getCpf())) {
			return false;
		}
		map.put(client.getCpf(), client);
		return  true;
	}

	@Override
	public void delete(Long cpf) {
		Client clientRegister = map.get(cpf);
		if(clientRegister != null) {
			map.remove(cpf, clientRegister);
		}
		
	}

	@Override
	public void toggle(Client client) {
		Client clienteRegister = map.get(client.getCpf());
		if(clienteRegister != null) {
			clienteRegister.setName(client.getName());
			clienteRegister.setPhone(client.getPhone());
			clienteRegister.setNum(client.getNum());
			clienteRegister.setAddress(client.getAddress());
			clienteRegister.setCity(client.getCity());
			clienteRegister.setState(client.getState());
		}	
	}

	@Override
	public Client consult(Long cpf) {
		return map.get(cpf);
		
	}

	@Override
	public Collection<Client> searchAll() {
		return map.values();
	}
	
}
