package pontoDeEquilibrio;

public class CustoFixo {
	
	double aguaMes;
	double energiaMes; 
	double aluguelMes; 
	double manutencaoMes; 
	double folhaPagamentoMes; 
	double taxasMes; 
	double outros; 
	Producao producao1; 
	
	public CustoFixo(double aguaMes, double energiaMes, double aluguelMes, double manutencaoMes, double folhaPagamentoMes, 
			double taxasMes, double outros){
		this.aguaMes = aguaMes;
		this.energiaMes = energiaMes; 
		this.aluguelMes = aluguelMes; 
		this.manutencaoMes = manutencaoMes; 
		this.folhaPagamentoMes = folhaPagamentoMes; 
		this.taxasMes = taxasMes;
		this.outros = outros; 
		
		}
	
		
	public double custoFixoTotal() {
		double somaCf = aguaMes +  energiaMes + aluguelMes + manutencaoMes + folhaPagamentoMes +taxasMes + outros; 
		return somaCf; 
	}
	
	public double custoFixoUnidade() {
		double custoFixoUnidade = custoFixoTotal() / producao1.qtde; 
		return custoFixoUnidade; 
	}
	
	
}
	

