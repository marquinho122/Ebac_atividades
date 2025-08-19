package domain;

import java.util.Objects;

public class Client {

	private String name;
	private Long cpf;
	private Long phone;
	private String address;
	private Integer num;
	private String city;
	private String state; 
	
	
	public Client() {
	}


	public Client(String name, Long cpf, Long phone, String address, Integer num, String city, String state) {
		this.name = name;
		this.cpf = cpf;
		this.phone = phone;
		this.address = address;
		this.num = num;
		this.city = city;
		this.state = state;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Long getCpf() {
		return cpf;
	}


	public Long getPhone() {
		return phone;
	}


	public void setPhone(Long phone) {
		this.phone = phone;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public Integer getNum() {
		return num;
	}


	public void setNum(Integer num) {
		this.num = num;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	@Override
	public int hashCode() {
		return Objects.hash(cpf);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Client other = (Client) obj;
		return Objects.equals(cpf, other.cpf);
	}


	@Override
	public String toString() {
		return "Client [name=" + name + ", cpf=" + cpf + "]";
	}

	
}
