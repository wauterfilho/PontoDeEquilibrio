package pontoDeEquilibrio2;

public class DadosDeEntrada {

	//Dados Empresa
	
	String empresa; 
	String cnpj; 
	
	//Dados Custo Variável
	
	String produto; 
	double materiaPrima; 
	double imposto; 
	int qtde;    
	double valorVendaProduto;
	
	//Dados Custo Fixo
	
	double aguaMes;
	double energiaMes; 
	double aluguelMes; 
	double manutencaoMes; 
	double folhaPagamentoMes; 
	double taxasMes; 
	double outros; 
	int qtdMax; 
	
	public DadosDeEntrada(String empresa, String cnpj ,String produto,
			double materiaPrima, double imposto, int qtde, double valorVendaProduto,
			double aguaMes, double energiaMes, double aluguelMes,	double manutencaoMes,
			double folhaPagamentoMes, 
			double taxasMes, double outros, int qtdMax ) {
		this.empresa = empresa; 
		this.cnpj = cnpj;
		this.produto = produto; 
		this.materiaPrima = materiaPrima; 
		this.imposto = imposto; 
		this.qtde = qtde;    
		this.valorVendaProduto= valorVendaProduto;
		this.aguaMes = aguaMes;
		this.energiaMes = energiaMes; 
		this.aluguelMes = aluguelMes; 
		this.manutencaoMes = manutencaoMes; 
		this.folhaPagamentoMes = folhaPagamentoMes; 
		this.taxasMes = taxasMes; 
		this.outros = outros; 
		this.qtdMax = qtdMax; 
	}
	
//	public DadosDeEntrada(String empresa, String cnpj ) {
//		this.empresa = empresa; 
//		this.cnpj = cnpj;
//	}
//	
//	public DadosDeEntrada(String produto,double materiaPrima, double imposto, int qtde, double valorVendaProduto ) {
//		this.produto = produto; 
//		this.materiaPrima = materiaPrima; 
//		this.imposto = imposto; 
//		this.qtde = qtde;    
//		this.valorVendaProduto= valorVendaProduto;
//	}
//	
//	public DadosDeEntrada(double aguaMes, double energiaMes, double aluguelMes,	double manutencaoMes, double folhaPagamentoMes, 
//	double taxasMes, double outros, int qtdMax ) {
//		this.aguaMes = aguaMes;
//		this.energiaMes = energiaMes; 
//		this.aluguelMes = aluguelMes; 
//		this.manutencaoMes = manutencaoMes; 
//		this.folhaPagamentoMes = folhaPagamentoMes; 
//		this.taxasMes = taxasMes; 
//		this.outros = outros; 
//		this.qtdMax = qtdMax; 
//	}
	
	}
