package pontoDeEquilibrio;

public class AppPontoEquilibrio {
	 

	public static void main(String[] args) {
		
		CustoFixo cF = new CustoFixo(100, 500, 1000, 500, 300, 100, 50); 
		CustoVariável cV = new CustoVariável("Bola", 2, 15); 
		Producao pr = new Producao(150, 300, 30, cF, cV );   	
		
		cF.producao1 = pr; 
		cV.producao2 = pr;
		
		PontoEquilibrio pE = new PontoEquilibrio(cF, cV, pr);		
		Produto prod = new Produto(cF, cV, pr, pE); 
		
		
		
		
		
		
		prod.exibirInformacoes();
				
		
	}
}
