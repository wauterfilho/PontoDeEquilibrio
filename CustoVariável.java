package pontoDeEquilibrio;

public class CustoVariável {
	
	String produto; 
	double materiaPrima; 
	double imposto; 
	Producao producao2; 
	
	
	
	public CustoVariável(String produto, double materiaPrima, double imposto) {
		this.produto = produto; 
		this.materiaPrima = materiaPrima; 
		this.imposto = imposto; 
	}
	
	
	public double calculoImposto() {
		double impostoProduto = producao2.valorVendaProduto * (imposto / 100); 
		return impostoProduto; 
	}
	
	public double totalCalculoImposto() {
		double totalImposto = calculoImposto() * producao2.qtde; 
		return totalImposto; 
	}
	
	public double calculoCustoVariavel() {
		double custoVariavelProduto = materiaPrima + calculoImposto(); 
		return custoVariavelProduto; 		
	}
	
	public double totalCalculoCustoVariavel() {
		double totalCustoVariavelProduto = calculoCustoVariavel() * producao2.qtde; 
		return totalCustoVariavelProduto;  
	}
	
	

}
