package pontoDeEquilibrio2;

public class CustoVariavel2 {
	
	DadosDeEntrada dadosVariavel; 
	
	
	public CustoVariavel2(DadosDeEntrada dadosVariavel) {
		this.dadosVariavel = dadosVariavel;
	}
	
	
	public double calculoImposto() {
		return dadosVariavel.valorVendaProduto * (dadosVariavel.imposto / 100); 
		  
	}
	
	public double totalCalculoImposto() {
		return calculoImposto() * dadosVariavel.qtde; 
	}
	
	public double calculoCustoVariavel() {
		return dadosVariavel.materiaPrima + calculoImposto(); 
				
	}
	
	public double totalCalculoCustoVariavel() {
		return calculoCustoVariavel() * dadosVariavel.qtde; 
		 
	}
	
	

}
