package pontoDeEquilibrio2;

import java.util.Scanner;

public class EntradaDados {
	
	DadosDeEntrada dadosEntrada; 
	
	Scanner scanner = new Scanner(System.in); 
	
	
	
	public DadosDeEntrada leituraDados () {
		System.out.println("Empresa: ");
		String empresa = scanner.nextLine(); 
		
		System.out.println("CNPJ: ");
		String cnpj = scanner.nextLine();
		
		System.out.println("Produto: ");
		String produto = scanner.nextLine();
		
		System.out.println("Matéria Prima em valor: ");
		double materiaPrima = scanner.nextDouble();
		
		System.out.println("Impostos em porcentagem: ");
		double imposto = scanner.nextDouble();
		
		System.out.println("Quantidade a ser produzida: ");
		int qtde = scanner.nextInt();
		
		System.out.println("Valor de venda do produto: ");
		double valorVendaProduto = scanner.nextDouble();
		
		System.out.println("Água mês: ");
		double aguaMes = scanner.nextDouble();
		
		System.out.println("Energia mês: ");
		double energiaMes = scanner.nextDouble();
		
		System.out.println("Aluguel mês: ");
		double aluguelMes = scanner.nextDouble();
		
		System.out.println("Manutenção mês: ");
		double manutencaoMes = scanner.nextDouble();
		
		System.out.println("Folha de pagamento mês: ");
		double folhaPagamentoMes = scanner.nextDouble();
		
		System.out.println("Taxas diversas mês: ");
		double taxasMes = scanner.nextDouble();
		
		System.out.println("Despesas diversas: ");
		double outros = scanner.nextDouble();
		
		System.out.println("Qual a capacidade máxima da prução: ");
		int qtdMax = scanner.nextInt();
		
		DadosDeEntrada dados = new DadosDeEntrada(empresa, cnpj, produto, materiaPrima, imposto, qtde,
				valorVendaProduto, aguaMes, energiaMes, aluguelMes, manutencaoMes, 
				folhaPagamentoMes, taxasMes, outros, qtdMax);
		
		dados.empresa = empresa; 
		dados.cnpj = cnpj; 
		dados.produto = produto; 
		dados.materiaPrima = materiaPrima; 
		dados.imposto = imposto; 
		dados.qtde = qtde; 
		dados.valorVendaProduto = valorVendaProduto; 
		dados.aguaMes = aguaMes; 
		dados.energiaMes = energiaMes; 
		dados.aluguelMes = aluguelMes; 
		dados.manutencaoMes = manutencaoMes; 
		dados.folhaPagamentoMes = folhaPagamentoMes; 
		dados.taxasMes = taxasMes; 
		dados.outros = outros; 
		dados.qtdMax = qtdMax; 
		
		
		return dados; 
		
		
	}
	
	

}
