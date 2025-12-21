package pontoDeEquilibrio2;



public class AppPontoEquilibrio2 {
	 
	 
	 

	public static void main(String[] args) {
		
	EntradaDados entrada = new EntradaDados(); 
	
	DadosDeEntrada dados = entrada.leituraDados(); 
	
	CustoFixo2 cF = new CustoFixo2(dados); 
	CustoVariavel2 cV = new CustoVariavel2(dados); 
	Producao2 prod = new Producao2(dados, cF, cV);
	PontoEquilibrio2 pont = new PontoEquilibrio2(dados, cF, cV, prod); 
	ProdutoParaDemonstracao2 demo = new ProdutoParaDemonstracao2(cF, cV, prod, pont, dados); 
	
	demo.exibirInformacoes();
	
	
	
	
	
	}
}
