package application;

import javax.swing.JOptionPane;

import dao.ClientMapDAO;
import dao.IClientDAO;
import domain.Client;

public class Program {

	private static IClientDAO iClientDAO;

	public static void main(String[] args) {

		iClientDAO = new ClientMapDAO();

		String option = JOptionPane.showInputDialog(null,
				"Digite 1 para cadastro, 2 para consultar, 3 para exclusão, 4 para alteração ou 5 para sair",
				"Green dinner", JOptionPane.INFORMATION_MESSAGE);

		while (!isOptionValid(option)) {
			if ("".equals(option)) {
				exit();
			}
			option = JOptionPane.showInputDialog(null,
					"Opção inválida digite 1 para cadastro, 2 para consulta, 3 para exclusão, 4 para alteração ou 5 para sair",
					"Green dinner", JOptionPane.INFORMATION_MESSAGE);
		}

		while (isOptionValid(option)) {

			if (isOptionExit(option)) {
				exit();
			} else if (isRegister(option)) {
				String dados = JOptionPane.showInputDialog(null,
						"Digite os dados do cliente separados por vígula, conforme exemplo: Nome, CPF, Telefone, Endereço, Número, Cidade e Estado",
						"Cadastro", JOptionPane.INFORMATION_MESSAGE);
				register(dados);
			} else if (isConsult(option)) {
				String dados = JOptionPane.showInputDialog(null, "Digite o CPF do cliente", "Consulta cliente",
						JOptionPane.INFORMATION_MESSAGE);
				consult(dados);
			} else if (isExclusao(option)) {
				String dados = JOptionPane.showInputDialog(null, "Digite o CPF do cliente", "Consulta cliente",
						JOptionPane.INFORMATION_MESSAGE);
				excluir(dados);
			} else if(isUpdate(option)) {
				 String dados = JOptionPane.showInputDialog(null,
	                        "Digite os dados do cliente separados por vígula, conforme exemplo: Nome, CPF, Telefone, Endereço, Número, Cidade e Estado",
	                        "Atualização", JOptionPane.INFORMATION_MESSAGE);
	                update(dados);
			}

			option = JOptionPane.showInputDialog(null,
					"Digite 1 para cadastro, 2 para consulta, 3 para exclusão , 4 para alteração ou 5 para sair",
					"Green dinner", JOptionPane.INFORMATION_MESSAGE);

		}

	}

	private static boolean isUpdate(String option) {
		if("4".equals(option)) {
			return true; 
		}
		return false;
	}

	private static void update(String dados) {
		String[] dadosSeparados = dados.split(",");
		String nameClient = dadosSeparados[0];
		long cpf = Long.parseLong(dadosSeparados[1]);
		long phone = Long.parseLong(dadosSeparados[2]);
		String address = dadosSeparados[3];
		int num = Integer.parseInt(dadosSeparados[4]);
		String city = dadosSeparados[5];
		String State = dadosSeparados[6];
        
		Client cliente = new Client(nameClient, cpf, phone, address, num, city, State);
		iClientDAO.toggle(cliente);
        
        
	}

	private static void register(String guiven) {
		String[] dadosSeparados = guiven.split(",");
		String nameClient = dadosSeparados[0];
		long cpf = Long.parseLong(dadosSeparados[1]);
		long phone = Long.parseLong(dadosSeparados[2]);
		String address = dadosSeparados[3];
		int num = Integer.parseInt(dadosSeparados[4]);
		String city = dadosSeparados[5];
		String State = dadosSeparados[6];

		Client client = new Client(nameClient, cpf, phone, address, num, city, State);
		Boolean isCadastrado = iClientDAO.register(client);
		if (isCadastrado) {
			JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso ", "Sucesso",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, "Cliente já se encontra cadastrado", "Erro",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private static boolean isConsult(String option) {
		if ("2".equals(option)) {
			return true;
		}
		return false;
	}

	private static void exit() {
		JOptionPane.showMessageDialog(null, "Até logo: ", "Sair", JOptionPane.INFORMATION_MESSAGE);
		System.exit(0);
	}

	private static boolean isOptionValid(String option) {
		if ("1".equals(option) || "2".equals(option) || "3".equals(option) || "4".equals(option)
				|| "5".equals(option)) {
			return true;
		}
		return false;
	}

	private static boolean isRegister(String option) {
		if ("1".equals(option)) {
			return true;
		}
		return false;
	}

	private static boolean isOptionExit(String option) {
		if ("5".equals(option)) {
			return true;
		}
		return false;
	}

	private static boolean isOptoinRegister(String option) {
		if ("1".equals(option)) {
			return true;
		}
		return false;
	}

	private static void excluir(String guiven) {
		iClientDAO.delete(Long.parseLong(guiven));
		JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso: ", "Sucesso",
				JOptionPane.INFORMATION_MESSAGE);
	}

	private static void consult(String dados) {
		Client cliente = iClientDAO.consult(Long.parseLong(dados));
		if (cliente != null) {
			JOptionPane.showMessageDialog(null, "Cliente encontrado: " + cliente.toString(), "Sucesso",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, "Cliente não encontrado: ", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
		}

	}

	private static boolean isExclusao(String opcao) {
		if ("3".equals(opcao)) {
			return true;
		}
		return false;
	}
}
