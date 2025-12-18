package pontoDeEquilibrio;

public class Producao {
	
	int qtde;    //quantidade que se deseja produzir
	double receitatotal; 
	
	double valorVendaProduto; 
	
	CustoFixo custoFixo; 
	CustoVariável custoVariavel1;
	
	public Producao(int qtde, double receitatotal, double valorVendaProduto, CustoFixo custoFixo, CustoVariável custoVariavel1) {
		this.qtde = qtde; 
		this.receitatotal = receitatotal; 
		this.valorVendaProduto = valorVendaProduto; 
		this.custoFixo = custoFixo; 
		this.custoVariavel1 = custoVariavel1; 
	}
	
	
	double custoTotal() {
		return custoFixo.custoFixoTotal()
				+ custoVariavel1.totalCalculoCustoVariavel();		
	}
	
	
	
		
	public double getLucroOuPrejuizo() {
		return receitaVendas() - custoTotal();   
	}
	
	
	double receitaVendas() {
		return  valorVendaProduto * qtde; 
		 
	}
	
	
	
	
	

}
