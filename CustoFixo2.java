package pontoDeEquilibrio2;

public class CustoFixo2 {
	
	DadosDeEntrada dadosFixo; 
	
	
	
		
	public CustoFixo2(DadosDeEntrada dadosFixo) {
		this.dadosFixo = dadosFixo; 
	}
		
	public double custoFixoTotal() {
		return dadosFixo.aguaMes 
				+  dadosFixo.energiaMes 
				+ dadosFixo.aluguelMes 
				+ dadosFixo.manutencaoMes 
				+ dadosFixo.folhaPagamentoMes 
				+ dadosFixo.taxasMes 
				+ dadosFixo.outros; 
		
	}
	
	public double custoFixoUnidade() {
		return custoFixoTotal() / dadosFixo.qtde; 
	}
	
	
}
	

