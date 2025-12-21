package pontoDeEquilibrio2;

public class PontoEquilibrio2 {
	
	CustoFixo2 custoFixo;
	CustoVariavel2 custoVariavel; 
	Producao2 producao; 
	DadosDeEntrada dadosPonto;
	
	public PontoEquilibrio2(DadosDeEntrada dadosPonto, CustoFixo2 custoFixo, CustoVariavel2 custoVariavel, Producao2 producao ) {
		this.dadosPonto = dadosPonto;
		this.custoFixo = custoFixo;
		this.custoVariavel = custoVariavel; 
		this.producao = producao; 
	}
	
	public double mcValor() {
		return dadosPonto.valorVendaProduto - custoVariavel.calculoCustoVariavel(); 
		 
	}
	
		
	public double imcIndice() {
		return mcValor() / producao.receitaVendas(); 
		 
		}
	
	
	//PE operacional Indica quantas unidades você precisa vender para zerar o resultado 
	
	public double pontoEquilibrioOperacional() {
		double peOperacional = custoFixo.custoFixoTotal() / mcValor(); 
		return peOperacional; 
	}
	
	//PE em valor Indica quanto a empresa precisa faturar em dinheiro 
	
	public double pontoEquilivrioValor() {
		double peValor = custoFixo.custoFixoTotal() / imcIndice(); 
		return peValor; 
	}
	
	
	

}
