package pontoDeEquilibrio;

public class PontoEquilibrio {
	CustoFixo custoFixo;
	CustoVariável custoVariavel; 
	Producao producao; 
	
	public PontoEquilibrio(CustoFixo custoFixo, CustoVariável custoVariavel, Producao producao ) {
		this.custoFixo = custoFixo;
		this.custoVariavel = custoVariavel; 
		this.producao = producao; 
	}
	
	public double mcValor() {
		double mcValor = producao.valorVendaProduto - custoVariavel.calculoCustoVariavel(); 
		return mcValor; 
	}
	
		
	public double imcIndice() {
		double imcIndice = mcValor() / producao.receitaVendas(); 
		return imcIndice; 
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
