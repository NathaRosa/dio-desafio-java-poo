
public class Main {

	public static void main(String[] args) {
		
		Cliente natha = new Cliente();
		natha.setNome("Nathã -");
		
		ContaCorrente cc = new ContaCorrente(natha);
		cc.depositar(100);
		ContaPoupanca poupanca = new ContaPoupanca(natha);
		
		cc.transferir(100, poupanca);
		
		cc.imprimirExtrato();
		poupanca.imprimirExtrato();
	}
}