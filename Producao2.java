package pontoDeEquilibrio2;

public class Producao2 {
	
	DadosDeEntrada dadosProducao; 
	CustoFixo2 custoFixo; 
	CustoVariavel2 custoVariavel1;
	
	public Producao2(DadosDeEntrada dadosProducao, CustoFixo2 custoFixo, CustoVariavel2 custoVariavel1) {
		this.dadosProducao = dadosProducao; 
		this.custoFixo = custoFixo; 
		this.custoVariavel1 = custoVariavel1; 
	}
	
	
	double custoTotal() {
		return custoFixo.custoFixoTotal()
				+ custoVariavel1.totalCalculoCustoVariavel();		
	}
	
	double custoTotalPorUnidade() {
		return (custoFixo.custoFixoTotal() + (custoVariavel1.totalCalculoCustoVariavel())) / dadosProducao.qtde; 
	}
	
			
	public double getLucroOuPrejuizo() {
		return receitaVendas() - custoTotal();   
	}
	
	
	double receitaVendas() {
		return  dadosProducao.valorVendaProduto * dadosProducao.qtde; 
		 
	}
	
	
	
	
	

}
